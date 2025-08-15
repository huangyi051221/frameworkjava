# MapService 历史记录

## 版本信息
- 日期：2025-08-15
- 作者：黄燚
- 模块：地图服务
- 描述：存储学习过程中，不断被优化淘汰的代码

## 历史代码
    /**
     * 原始版本：构建城市缓存（无分布式锁版本）
     *
     * 特点：
     *  - 启动时直接查数据库构建缓存，不管是否已有其他节点在执行
     *  - 简单粗暴，在单节点或低并发下可用
     *  - 在多节点/高并发下可能会有多个线程/节点同时查数据库，导致数据库压力过大
     *
     * 用途：
     *  - 早期版本的缓存预热方案
     *  - 后续被 buildCityCache() 替代，避免并发构建缓存
     */
    private void loadCityPinyinInfo(List<SysRegion> list) {
        Map<String, List<SysRegionDTO>> result = new TreeMap<>();
        for (SysRegion sysRegion : list) {
            if(sysRegion.getLevel().equals(MapConstants.CITY_LEVEL)){
                SysRegionDTO dto = new SysRegionDTO();
                BeanCopyUtil.copyProperties(sysRegion, dto);
                //拿出首字母
                String firstChar = dto.getPinyin().toUpperCase().substring(0, 1);
                //判断是否出现过首字母
                if(result.containsKey(firstChar)){
                    //出现过直接获取 map 中的 List.add()
                    result.get(firstChar).add(dto);
                }else {
                    //没出现过先创建 List 再放入 map
                    List<SysRegionDTO> tmp = new ArrayList<>();
                    tmp.add(dto);
                    result.put(firstChar, tmp);
                }
            }
        }
        //构建缓存
        CacheUtil.setL2Cache(redisService,MapConstants.CACHE_MAP_CITY_PINYIN_KEY,result,caffeineCache,120L, TimeUnit.SECONDS);
    }

    private void loadCityInfo(List<SysRegion> list){
        List<SysRegionDTO> result = new ArrayList<SysRegionDTO>();
        for (SysRegion sysRegion : list) {
            if(sysRegion.getLevel().equals(MapConstants.CITY_LEVEL)){
                SysRegionDTO sysRegionDTO = new SysRegionDTO();
                BeanCopyUtil.copyProperties(sysRegion, sysRegionDTO);
                result.add(sysRegionDTO);
            }
        }
        CacheUtil.setL2Cache(redisService,MapConstants.CACHE_MAP_CITY_KEY,result,caffeineCache,120L, TimeUnit.SECONDS);
    }



    /**
     * 城市列表查询 V1 mysql
     * @return 全部城市信息
     */
    public List<SysRegionDTO> getCityListV1() {
        List<SysRegionDTO> result = new ArrayList<SysRegionDTO>();
        List<SysRegion> list = regionMapper.selectAllRegion();
        for (SysRegion sysRegion : list) {
            if(sysRegion.getLevel().equals(MapConstants.CITY_LEVEL)){
                SysRegionDTO sysRegionDTO = new SysRegionDTO();
                BeanCopyUtil.copyProperties(sysRegion, sysRegionDTO);
                result.add(sysRegionDTO);
            }
        }
        return result;
    }


    /**
     * 城市列表查询 V2 redis + mysql
     * @return 全部城市信息
     */
    public List<SysRegionDTO> getCityListV2() {
        List<SysRegionDTO> result = new ArrayList<SysRegionDTO>();
        List<SysRegionDTO> cache  = redisService.getCacheObject(MapConstants.CACHE_MAP_CITY_KEY
                , new TypeReference<List<SysRegionDTO>>() {});
        if(cache!=null){
            return cache;
        }
        List<SysRegion> list = regionMapper.selectAllRegion();
        for (SysRegion sysRegion : list) {
            if(sysRegion.getLevel().equals(MapConstants.CITY_LEVEL)){
                SysRegionDTO sysRegionDTO = new SysRegionDTO();
                BeanCopyUtil.copyProperties(sysRegion, sysRegionDTO);
                result.add(sysRegionDTO);
            }
        }
        redisService.setCacheObject(MapConstants.CACHE_MAP_CITY_KEY, result);
        return result;
    }

    /**
     * 城市列表查询V3 caffeine + redis + mysql
     * @return 全部城市信息
     */
    public List<SysRegionDTO> getCityListV3() {
        List<SysRegionDTO> result = new ArrayList<SysRegionDTO>();
        List<SysRegionDTO> cache  = CacheUtil.getL2Cache(redisService, MapConstants.CACHE_MAP_CITY_KEY, new TypeReference<List<SysRegionDTO>>() {
        },caffeineCache);
                redisService.getCacheObject(MapConstants.CACHE_MAP_CITY_KEY
                , new TypeReference<List<SysRegionDTO>>() {});
        if(cache!=null){
            return cache;
        }
        List<SysRegion> list = regionMapper.selectAllRegion();
        for (SysRegion sysRegion : list) {
            if(sysRegion.getLevel().equals(MapConstants.CITY_LEVEL)){
                SysRegionDTO sysRegionDTO = new SysRegionDTO();
                BeanCopyUtil.copyProperties(sysRegion, sysRegionDTO);
                result.add(sysRegionDTO);
            }
        }
        CacheUtil.setL2Cache(redisService,MapConstants.CACHE_MAP_CITY_KEY,result,caffeineCache,60L, TimeUnit.SECONDS);
        return result;
    }

## 笔记
### 腾讯地图 POI 搜索数据流
```mermaid
flowchart TD
A[SuggestSearchDTO <br>(输入参数)] --> B[QQMapProviderImpl.searchQQMapPlaceByRegion(...)]
B --> C[调用腾讯地图 API]
C --> D[返回 JSON]
D --> E[(反序列化)]
E --> F[PoiListDTO <br>(继承 QQMapBaseResponseDTO)]
F --> F1[status]
F --> F2[message]
F --> F3[request_id]
F --> F4[count]
F --> F5[data: List<PoiDTO>]
F5 --> G1[id]
F5 --> G2[title]
F5 --> G3[address]
F5 --> G4[type]
F5 --> G5[location: LocationDTO]
G5 --> H1[lat]
G5 --> H2[lng]
```

### 调用链路（从前端到腾讯 API）
```mermaid
[Controller 层]
  ↓ 接收请求参数
PlaceSearchReqDTO  (前端传 keyword、id、pageNo、pageSize)
  ↓ 拷贝字段 + 加工
MapServiceImpl.searchSuggestOnMap()
  ↓
SuggestSearchDTO  (适配给第三方 API：pageIndex、id 转 String)
  ↓ 调用
QQMapProviderImpl.searchQQMapPlaceByRegion()
  ↓
RestTemplate.getForEntity(url, PoiListDTO.class)
  ↓
[腾讯地图 API 返回 JSON]
  ↓ 反序列化
PoiListDTO（内部包含 List<PoiDTO>，PoiDTO 内含 LocationDTO）
  ↓
[业务可选加工]
转换成 List<SearchPoiDTO>
  ↓
返回给 Controller 层
  ↓
前端接收数据

```