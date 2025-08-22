package com.huangyi.fileservice.domain.DTO;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
/**
 * 文件数据传输对象
 */
@Getter
@Setter
@ToString
public class FileDTO {
    /**
     * 文件名.后缀名
     */
    private String name;
    /**
     * 路径信息
     */
    private String url;
    /**
     * 目录
     */
    private String key;
}
