package com.huangyi.mstemplateservice.controller;

import com.huangyi.commondomain.domain.R;
import com.huangyi.mstemplateservice.userinfo.UserInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/test")
public class TestController {
    // /test/info
    @GetMapping("/info")
    public void info() {
        log.info("接⼝调⽤测试");
    }

    @RequestMapping("/restResult")
    public R<UserInfo> test(int id) {
        if(id>0){
            UserInfo userInfo = new UserInfo();
            userInfo.setUsername("test");
            userInfo.setPassword("123456");
            return R.ok(userInfo);
        }
        return R.fail();
    }
}
