package com.huangyi.adminservice.user.service;

import com.huangyi.adminapi.appuser.domain.dto.AppUserDTO;
import com.huangyi.adminapi.appuser.domain.dto.AppUserListReqDTO;
import com.huangyi.adminapi.appuser.domain.dto.UserEditReqDTO;
import com.huangyi.commoncore.domain.dto.BasePageDTO;

import java.util.List;


/**
 * C端用户服务层接口
 */
public interface IAppUserService {

    /**
     * 根据微信注册用户
     * @param openId 用户微信ID
     * @return C端用户DTO
     */
    AppUserDTO registerByOpenId(String openId);

    /**
     * 根据openId查询用户信息
     * @param openId 用户微信ID
     * @return C端用户DTO
     */
    AppUserDTO findByOpenId(String openId);


    /**
     * 编辑C端用户
     * @param userEditReqDTO C端用户DTO
     * @return void
     */
    void edit(UserEditReqDTO userEditReqDTO);


    /**
     * 查询C端用户
     * @param appUserListReqDTO 查询C端用户DTO
     * @return C端用户分页结果
     */
    BasePageDTO<AppUserDTO> getUserList(AppUserListReqDTO appUserListReqDTO);

    /**
     * 根据用户ID获取用户信息
     * @param userId 用户ID
     * @return C端用户DTO
     */
    AppUserDTO findById(Long userId);

    /**
     * 根据用户ID列表获取用户列表信息
     * @param userIds 用户ID列表
     * @return C端用户DTO列表
     */
    List<AppUserDTO> getUserList(List<Long> userIds);

    /**
     * 根据手机号查询用户信息
     * @param phoneNumber 手机号
     * @return C端用户DTO
     */
    AppUserDTO findByPhone(String phoneNumber);


    /**
     * 根据手机号注册用户
     * @param phoneNumber 手机号
     * @return C端用户DTO
     */
    AppUserDTO registerByPhone(String phoneNumber);
}
