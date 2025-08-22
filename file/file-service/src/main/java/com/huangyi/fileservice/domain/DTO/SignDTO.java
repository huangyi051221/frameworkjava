package com.huangyi.fileservice.domain.DTO;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
/**
 * 上传签名数据传输对象
 */
@Getter
@Setter
@ToString
public class SignDTO {
    /**
     * 签名
     */
    private String signature;
    /**
     * 派⽣密钥的参数集
     */
    private String xOSSCredential;
    /**
     * 请求的时间
     */
    private String xOSSDate;
    /**
     * 策略
     */
    private String policy;
    /**
     * 上传地址
     */
    private String host;
    /**
     * 路径前缀
     */
    private String pathPrefix;


}
