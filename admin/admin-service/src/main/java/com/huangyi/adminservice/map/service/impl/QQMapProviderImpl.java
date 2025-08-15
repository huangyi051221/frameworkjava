package com.huangyi.adminservice.map.service.impl;


import com.huangyi.adminapi.map.constants.MapConstants;
import com.huangyi.adminservice.map.domain.dto.GeoResultDTO;
import com.huangyi.adminservice.map.domain.dto.LocationDTO;
import com.huangyi.adminservice.map.domain.dto.PoiListDTO;
import com.huangyi.adminservice.map.domain.dto.SuggestSearchDTO;
import com.huangyi.adminservice.map.service.IMapProvider;
import com.huangyi.commondomain.domain.ResultCode;
import com.huangyi.commondomain.exception.ServiceException;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


/**
 * 腾讯地图服务的实现类
 */
@RefreshScope
@Component
@Data
@Slf4j
@ConditionalOnProperty(value = "map.type", havingValue = "qqmap")
public class QQMapProviderImpl implements IMapProvider {

    /**
     * 腾讯位置服务域名
     */
    @Value("${qqmap.apiServer}")
    private String apiServer;

    /**
     * 调用腾讯位置服务的秘钥
     */
    @Value("${qqmap.key}")
    private String key;

    @Autowired
    private RestTemplate restTemplate;
    /**
     * 根据关键词(Id,pageIndex,pageSize,keyWord)搜索地点
     * @param suggestSearchDTO 搜索条件
     * @return 搜索结果
     */
    @Override
    public PoiListDTO searchQQMapPlaceByRegion(SuggestSearchDTO suggestSearchDTO) {
        // 1 构建请求url
        String url = String.format(
                apiServer + MapConstants.QQMAP_API_PLACE_SUGGESTION +
                        "?key=%s&region=%s&region_fix=1&page_index=%s&page_size=%s&keyword=%s",
                key, suggestSearchDTO.getId(), suggestSearchDTO.getPageIndex(), suggestSearchDTO.getPageSize(),suggestSearchDTO.getKeyword()
        );
        // 2 直接发送请求，并拿到返回结果再做对象转换
        ResponseEntity<PoiListDTO> response =  restTemplate.getForEntity(url, PoiListDTO.class);
        if (!response.getStatusCode().is2xxSuccessful()) {
            log.error("获取关键词查询结果异常", response);
            throw new ServiceException(ResultCode.QQMAP_QUERY_FAILED);
        }
        //status code 和 headers 对业务逻辑来说不重要，只保留 body 作为返回值。
        //page_index page_size 请求 URL 手动传输
        return response.getBody();
    }

    /**
     * 根据经纬度来获取区域信息
     * @param locationDTO 经纬度
     * @return 区域信息
     */
    @Override
    public GeoResultDTO getQQMapDistrictByLonLat(LocationDTO locationDTO) {
        // 1 构建请求url
        String url = String.format(apiServer + MapConstants.QQMAP_GEOCODER +
                        "?key=%s&location=%s",
                key, locationDTO.formatInfo()
        );
        // 2 直接发送请求，并拿到返回结果再做对象转换
        ResponseEntity<GeoResultDTO> response =  restTemplate.getForEntity(url, GeoResultDTO.class);
        if (!response.getStatusCode().is2xxSuccessful()) {
            log.error("根据经纬度来获取区域信息查询结果异常", response);
            throw new ServiceException(ResultCode.QQMAP_QUERY_FAILED);
        }
        return response.getBody();
    }
}
