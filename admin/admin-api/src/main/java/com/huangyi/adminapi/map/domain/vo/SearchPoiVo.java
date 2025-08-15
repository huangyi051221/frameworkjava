package com.huangyi.adminapi.map.domain.vo;

import lombok.Data;

/**
 * 查询结果VO，自己系统定义的 业务层输出格式
 */
@Data
public class SearchPoiVo {

    /**
     * 地点名称
     */
    private String title;

    /**
     * 地点地址
     */
    private String address;

    /**
     * 经度
     */
    private Double longitude;

    /**
     * 纬度
     */
    private Double latitude;
}
