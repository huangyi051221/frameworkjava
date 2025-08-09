package com.huangyi.commoncore.utils.userinfo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class UserInfo {
    private String username;
    private String password;
    private LocalDateTime birthday;
}
