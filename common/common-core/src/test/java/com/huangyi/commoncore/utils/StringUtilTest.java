package com.huangyi.commoncore.utils;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class StringUtilTest {
    @Test
    public void isMatchTests() {
        //精确匹配
//        String pattern = "/sys/bc";
//        System.out.println(StringUtil.isMatch(pattern, "/sys/bc"));
//        System.out.println(StringUtil.isMatch(pattern,"/sys/abc"));
        //? 表⽰单个任意字符;
//        String pattern = "/sys/?bc";
//        System.out.println(StringUtil.isMatch(pattern,"/sys/abc"));
//        System.out.println(StringUtil.isMatch(pattern,"/sys/cbc"));
//        System.out.println(StringUtil.isMatch(pattern,"/sys/acbc"));
//        System.out.println(StringUtil.isMatch(pattern,"/sdsa/abc"));
//        System.out.println(StringUtil.isMatch(pattern,"/sys/abcw"));
//        System.out.println(StringUtil.isMatch(pattern,"/sys/abc/w"));
        //通配符* 表⽰⼀层路径内的任意字符串，不可跨层级; 在url中⼀个 / 就是⼀个层级
//        String pattern = "/sys/*/bc";
//        System.out.println(StringUtil.isMatch(pattern,"/sys/a/bc"));
//
//        System.out.println(StringUtil.isMatch(pattern,"/sys/sdasdsadsad/bc"));
//        System.out.println(StringUtil.isMatch(pattern,"/sys/a/b/bc"));
//        System.out.println(StringUtil.isMatch(pattern,"/b/bc"));
//        System.out.println(StringUtil.isMatch(pattern,"/sys/a"));
        //双通配符** 表⽰任意层路径的任意字符，可跨层级
//        String pattern = "/sys/**/bc";
//        System.out.println(StringUtil.isMatch(pattern, "/sys/a/bc"));
//        System.out.println(StringUtil.isMatch(pattern,
//                "/sys/sdasdsadsad/bc"));
//        System.out.println(StringUtil.isMatch(pattern, "/sys/a/b/bc"));
//        System.out.println(StringUtil.isMatch(pattern,
//                "/sys/a/b/s/23/432/fdsf///bc"));
//        System.out.println(StringUtil.isMatch(pattern,
//                "/a/b/s/23/432/fdsf///bc"));
//        System.out.println(StringUtil.isMatch(pattern,
//                "/sys/a/b/s/23/432/fdsf///"));
    }
    @Test
    public void matchesTests() {
        String pattern1 = "/admin/**/bc";
        String pattern2 = "/file/**/bc";
        List<String> patternList = new ArrayList<>();
        patternList.add(pattern1);
        patternList.add(pattern2);
        System.out.println(StringUtil.matches(patternList, "/admin/ew/wqe/wqeqw/eqwe/bc"));

        System.out.println(StringUtil.matches(patternList, "/file/sewq/ewq/ewqeqwe/eqwe23/323/bc"));
        System.out.println(StringUtil.matches(patternList, "a/a/bc"));
    }

}
