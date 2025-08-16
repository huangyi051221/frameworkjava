package com.huangyi.adminapi.map.feign;

import com.huangyi.adminapi.map.domain.dto.LocationReqDTO;
import com.huangyi.adminapi.map.domain.dto.PlaceSearchReqDTO;
import com.huangyi.adminapi.map.domain.vo.RegionCityVo;
import com.huangyi.adminapi.map.domain.vo.RegionVO;
import com.huangyi.adminapi.map.domain.vo.SearchPoiVo;
import com.huangyi.commondomain.domain.R;
import com.huangyi.commondomain.domain.vo.BasePageVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 地图服务
 */
@FeignClient(contextId = "mapFeignClient",value = "admin")
public interface MapFeignClient {
    /**
     * 城市列表查询
     * @return 城市列表信息
     */
    @GetMapping("/map/city_list")
    R<List<RegionVO>> getCityList();
    /**
     * 拼音归类的城市查询
     * @return 城市字母与城市列表的MAP
     */
    @GetMapping("/map/city_pinyin_list")
    R<Map<String, List<RegionVO>>> getCityPyList();

    /**
     * 根据父级区域ID获取子级区域列表
     * @param parentId 父级区域ID
     * @return 子级区域列表
     */
    @GetMapping("/map/region_children_list")
    R<List<RegionVO>> regionChildren(@RequestParam Long parentId);

    /**
     * 获取热门城市列表
     * @return 返回热门城市列表
     */
    @GetMapping("/map/city_host_list")
    R<List<RegionVO>> getCityHostList();

    /**
     * 根据地点搜索
     * @param placeSearchReqDTO 搜索条件
     * @return 搜索结果
     */
    @PostMapping("/map/search")
    R<BasePageVO<SearchPoiVo>> searchSuggestOnMap(@RequestBody PlaceSearchReqDTO placeSearchReqDTO);

    /**
     * 根据经纬度来定位城市
     * @param locationReqDTO 经纬度信息
     * @return 城市信息
     */
    @PostMapping("/map/locate_city_by_location")
    R<RegionCityVo> locateCityByLocation(@RequestBody LocationReqDTO locationReqDTO);
}
