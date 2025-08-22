package com.huangyi.adminservice.map.controller;


import com.huangyi.adminapi.map.domain.dto.LocationReqDTO;
import com.huangyi.adminapi.map.domain.dto.PlaceSearchReqDTO;
import com.huangyi.adminapi.map.domain.vo.RegionCityVo;
import com.huangyi.adminapi.map.domain.vo.RegionVO;
import com.huangyi.adminapi.map.domain.vo.SearchPoiVo;
import com.huangyi.adminapi.map.feign.MapFeignClient;
import com.huangyi.adminservice.map.domain.dto.RegionCityDTO;
import com.huangyi.adminservice.map.domain.dto.SearchPoiDTO;
import com.huangyi.adminservice.map.domain.dto.SysRegionDTO;
import com.huangyi.adminservice.map.service.IMapService;
import com.huangyi.commoncore.domain.dto.BasePageDTO;
import com.huangyi.commoncore.utils.BeanCopyUtil;
import com.huangyi.commondomain.domain.R;
import com.huangyi.commondomain.domain.vo.BasePageVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 地图控制端
 */
@RestController
@Slf4j
public class MapController implements MapFeignClient {
    /**
     * 地图服务类
     */
    @Autowired
    private IMapService mapService;



    /**
     * 城市列表查询
     * @return 全部城市列表信息
     */
    public R<List<RegionVO>> getCityList() {
        List<SysRegionDTO> regionDTOS = mapService.getCityList();
        // 先判断 regionDTOS 是否为 null 或空
        if (regionDTOS == null || regionDTOS.isEmpty()) {
            return R.ok(Collections.emptyList()); // 返回一个空列表而不是 null
        }
//        List<RegionVO> result = BeanCopyUtil.copyListProperties(regionDTOS,RegionVO::new);
        return R.ok(BeanCopyUtil.copyListProperties(regionDTOS,RegionVO::new));
    }

    /**
     * 拼音归类的城市查询
     * @return 城市字母与城市列表的MAP
     */
    @Override
    public R<Map<String, List<RegionVO>>> getCityPyList() {
        //使用 LinkedHashMap 保证顺序
        Map<String, List<RegionVO>> result = new LinkedHashMap<>();
        Map<String, List<SysRegionDTO>> regionDTOS = mapService.getCityPyList();
        if (regionDTOS == null || regionDTOS.isEmpty()) {
            // 上游没数据时，直接返回空结果而不是 null，避免前端 NPE
            return R.ok(result);
        }

        for (Map.Entry<String, List<SysRegionDTO>> entry : regionDTOS.entrySet()) {
            result.put(entry.getKey(), BeanCopyUtil.copyListProperties(entry.getValue(),RegionVO::new));
        }

        return R.ok(result);
    }

    /**
     * 根据父级区域ID获取子级区域列表
     * @param parentId 父级区域ID
     * @return 子级区域列表
     */
    @Override
    public R<List<RegionVO>> regionChildren(Long parentId) {
        List<SysRegionDTO> regionDTOS = mapService.getRegionChildren(parentId);
        if (regionDTOS == null || regionDTOS.isEmpty()) {
            return R.ok(Collections.emptyList());
        }
//        List<RegionVO> result = BeanCopyUtil.copyListProperties(regionDTOS,RegionVO::new);
        return R.ok(BeanCopyUtil.copyListProperties(regionDTOS,RegionVO::new));
    }

    /**
     * 获取热门城市列表
     * @return 返回热门城市列表
     */
    @Override
    public R<List<RegionVO>> getCityHostList() {
        List<SysRegionDTO> hotCityList = mapService.getCityHostList();
        if (hotCityList == null || hotCityList.isEmpty()) {
            return R.ok(Collections.emptyList());
        }
        return R.ok(BeanCopyUtil.copyListProperties(hotCityList,RegionVO::new));
    }

    /**
     * 根据地点(id + keyword)搜索
     * @param placeSearchReqDTO 搜索条件
     * @return 搜索结果
     */
    @Override
    public R<BasePageVO<SearchPoiVo>> searchSuggestOnMap(@RequestBody PlaceSearchReqDTO placeSearchReqDTO) {
        BasePageDTO<SearchPoiDTO> searchPoiDTOBasePageDTO = mapService.searchSuggestOnMap(placeSearchReqDTO);
        BasePageVO<SearchPoiVo> result = new BasePageVO<>();
        BeanCopyUtil.copyProperties(searchPoiDTOBasePageDTO,result);
        return R.ok(result);
    }

    /**
     * 根据经纬度来定位城市
     * @param locationReqDTO 经纬度信息
     * @return 城市信息
     */
    @Override
    public R<RegionCityVo> locateCityByLocation(LocationReqDTO locationReqDTO) {
        RegionCityDTO regionCityDTO = mapService.getCityByLocation(locationReqDTO);
        RegionCityVo result = new RegionCityVo();
        BeanUtils.copyProperties(regionCityDTO,result);
        return R.ok(result);
    }


}
