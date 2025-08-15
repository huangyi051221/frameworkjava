package com.huangyi.adminservice.map.domain.dto;

import lombok.Data;
import java.util.List;

/**
 * 腾讯地图 API 返回的原始响应格式
 * 在继承父类通用字段的基础上，扩展出当前接口特有的字段，实现业务功能
 */
@Data
public class PoiListDTO extends QQMapBaseResponseDTO {

    /**
     * 本次搜索的结果数
     */
    private Integer count;

    /**
     * 查出来的poi列表
     */
    private List<PoiDTO> data;

}
