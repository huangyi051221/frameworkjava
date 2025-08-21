package com.huangyi.portalservice.user.service;


import com.huangyi.adminapi.appuser.domain.dto.UserEditReqDTO;
import com.huangyi.commonsecurity.dto.TokenDTO;
import com.huangyi.portalservice.user.entity.dto.LoginDTO;
import com.huangyi.portalservice.user.entity.dto.UserDTO;

/**
 * 门户用户服务接口
 */
public interface IUserService {


    TokenDTO login(LoginDTO loginDTO);

    void edit(UserEditReqDTO userEditReqDTO);

    UserDTO getLoginUser();

    void logout();

    String sendCode(String phone);
}
