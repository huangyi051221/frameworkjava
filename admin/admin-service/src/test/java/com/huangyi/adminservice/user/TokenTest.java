//package com.huangyi.adminservice.user;
//
//import com.huangyi.adminservice.AdminServiceApplication;
//import com.huangyi.commonsecurity.dto.LoginUserDTO;
//import com.huangyi.commonsecurity.service.TokenService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//@SpringBootTest(classes = AdminServiceApplication.class)
//public class TokenTest {
//    @Autowired
//    private TokenService tokenService;
//
//    @Test
//    void tokenTest() {
//        LoginUserDTO loginUserDTO = new LoginUserDTO();
//        loginUserDTO.setUserId(100L);
//        loginUserDTO.setUserName("zhangSan");
//        loginUserDTO.setUserFrom("sys");
//        tokenService.createToken(loginUserDTO);
//    }
//}
