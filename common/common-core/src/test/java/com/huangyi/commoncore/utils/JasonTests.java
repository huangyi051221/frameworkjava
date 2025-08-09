package com.huangyi.commoncore.utils;


import com.huangyi.commoncore.utils.userinfo.UserInfo;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import java.util.*;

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

    @Test
    public void obj2String(){
        UserInfo userInfo = new UserInfo();
        userInfo.setPassword("123456");
        userInfo.setUsername("zhangsan");
        List<UserInfo> list = new ArrayList<>();
        list.add(userInfo);
        System.out.println(JsonUtil.obj2String(list));
        /*[{"username":"zhangsan","password":"123456"}]*/
    }

    @Test
    public void string2ObjList(){
        String str = "[{\"username\":\"zhangsan\",\"password\":\"123456\"}]";
        List userInfoList2 = JsonUtil.string2Obj(str, List.class);
        System.out.println(JsonUtil.string2Obj(str, UserInfo.class));
        List<UserInfo> userInfoList = JsonUtil.string2List(str, UserInfo.class);
        System.out.println(userInfoList.toString());
    }

    @Test
    public void string2Map(){
//        LinkedHashMap<String,UserInfo> stringMap1 = new LinkedHashMap<>();
//        UserInfo userInfo = new UserInfo();
//        userInfo.setPassword("123456");
//        userInfo.setUsername("zhangsan");
//        stringMap1.put("重点学生",userInfo);
//        System.out.println(JsonUtil.obj2String(stringMap1));
        /*{"重点学生":{"username":"zhangsan","password":"123456"}}*/
        String str = "{\"重点学生\":{\"username\":\"zhangsan\",\"password\":\"123456\"}}";
        Map<String,UserInfo> list2Map = JsonUtil.string2Map(str,UserInfo.class);
        UserInfo list2Obj = JsonUtil.string2Obj(str,UserInfo.class);
        System.out.println(list2Map.toString());
        System.out.println(list2Obj.toString());

//        String str = JsonUtil.obj2String(stringMap1);//    第一个参数： 字符串  第二个参数：key-value 中的 value
//        Map<String,String> stringMap2 = JsonUtil.string2Map(str,String.class);
//        System.out.println(stringMap2.toString());
    }
    @Test
    public void localDataTimeTest(){
        UserInfo userinfo = new UserInfo();
//        userinfo.setPassword("123456");
//        userinfo.setUsername("zhangsan");
//        userinfo.setBirthday(LocalDateTime.now());
        String s = JsonUtil.obj2String(userinfo);
        System.out.println(s);
//        String s = "{\"username\":\"zhangsan\",\"password\":\"123456\",\"birthday\":\"2025-08-09 14:13:09\"}";
//        UserInfo userInfo = JsonUtil.string2Obj(s, UserInfo.class);
//        System.out.println(userInfo);

    }
}
