package com.huangyi.commoncore.utils;


import com.huangyi.commoncore.utils.userinfo.UserInfo;
import org.junit.jupiter.api.Test;

public class JasonTests {

    @Test
    public void obj2StringTest() {
        UserInfo userInfo = new UserInfo();
        userInfo.setPassword("123456");
        userInfo.setUsername("zhangsan");
        System.out.println(JsonUtil.obj2String(userInfo));
        /*{
            "username" : "zhangsan",
             "password" : "123456"
        }*/
    }
    @Test
    public void obj2StringTest2() {
        UserInfo userInfo = new UserInfo();
        userInfo.setPassword("123456");
        userInfo.setUsername("zhangsan");
        System.out.println(JsonUtil.obj2StringPretty(userInfo));
    }
    @Test
    public void string2ObjTest() {
        String str ="{\"username\":\"zhangsan\",\"password\":\"123456\"}";
        System.out.println(JsonUtil.string2Obj(str, UserInfo.class));
    }
}
