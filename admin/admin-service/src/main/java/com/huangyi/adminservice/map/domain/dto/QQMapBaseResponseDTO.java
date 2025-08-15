package com.huangyi.adminservice.map.domain.dto;


import lombok.Data;

/**
 * 腾讯位置服务响应基类
 * 装腾讯位置服务响应的 通用部分, 相当于“所有腾讯地图 API 响应的模板头”
 */
@Data
public class QQMapBaseResponseDTO {

    /**
     * 响应码  0表示成功
     */
    private Integer status;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 请求ID
     */
    private String request_id;
}