package com.huangyi.commonsecurity.dto;

import lombok.Data;

/**
 * 用户信息上下文
 */
@Data
public class LoginUserDTO {

    /**
     * 用户标识
     * 对应 SecurityConstants USER_KEY 属性
     */
    private String token;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户来源
     */
    private String userFrom;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 登录时间
     */
    private Long loginTime;

    /**
     * 过期时间
     */
    private Long expireTime;
}
