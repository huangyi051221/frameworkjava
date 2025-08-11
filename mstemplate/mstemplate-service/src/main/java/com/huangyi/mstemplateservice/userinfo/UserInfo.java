package com.huangyi.mstemplateservice.userinfo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserInfo {
    private String username;
    private String password;
    private LocalDateTime birthday;
}
