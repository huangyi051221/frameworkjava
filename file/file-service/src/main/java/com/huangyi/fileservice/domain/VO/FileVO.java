package com.huangyi.fileservice.domain.VO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
/**
 * 文件视图对象
 */
@Getter
@Setter
@ToString
public class FileVO {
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
