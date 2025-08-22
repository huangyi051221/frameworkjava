package com.huangyi.adminservice.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.huangyi.adminservice.user.domain.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 处理sys_user表
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
    /**
     * 根据手机号查询用户
     * @param phoneNumber 用户手机号
     * @return 用户信息
     */
    SysUser selectByPhoneNumber(@Param("phoneNumber") String phoneNumber);

    /**
     * 获取用户列表
     * @param sysUser 查询条件
     * @return 用户列表
     */
    List<SysUser> selectList(SysUser sysUser);
}
