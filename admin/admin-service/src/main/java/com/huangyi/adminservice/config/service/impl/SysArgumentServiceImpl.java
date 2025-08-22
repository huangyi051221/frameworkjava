package com.huangyi.adminservice.config.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huangyi.adminapi.config.domain.dto.ArgumentAddReqDTO;
import com.huangyi.adminapi.config.domain.dto.ArgumentDTO;
import com.huangyi.adminapi.config.domain.dto.ArgumentEditReqDTO;
import com.huangyi.adminapi.config.domain.dto.ArgumentListReqDTO;
import com.huangyi.adminapi.config.domain.vo.ArgumentVO;
import com.huangyi.adminservice.config.domain.entity.SysArgument;
import com.huangyi.adminservice.config.mapper.SysArgumentMapper;
import com.huangyi.adminservice.config.service.ISysArgumentService;
import com.huangyi.commondomain.domain.ResultCode;
import com.huangyi.commondomain.domain.vo.BasePageVO;
import com.huangyi.commondomain.exception.ServiceException;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

/**
 * 参数服务实现类
 */
@Service
public class SysArgumentServiceImpl implements ISysArgumentService {

    /**
     * 参数接口服务类
     */
    @Resource
    private SysArgumentMapper sysArgumentMapper;

    /**
     * 新增参数
     * @param argumentAddReqDTO 添加参数DTO
     * @return 参数ID
     */
    @Override
    public Long add(ArgumentAddReqDTO argumentAddReqDTO) {
        // 1 查询数据库已有数据, 业务主键 和 名字不能重复
        SysArgument sysArgument = sysArgumentMapper.selectOne(new LambdaQueryWrapper<SysArgument>()
                .eq(SysArgument::getConfigKey, argumentAddReqDTO.getConfigKey())
                .or()
                .eq(SysArgument::getName, argumentAddReqDTO.getName())
        );
        // 2 判断查到的结果，存在抛异常 不存在直接新增
        if (sysArgument != null) {
            throw new ServiceException("参数已存在", ResultCode.INVALID_REGION.getCode());
        }
        sysArgument = new SysArgument();
        sysArgument.setName(argumentAddReqDTO.getName());
        sysArgument.setConfigKey(argumentAddReqDTO.getConfigKey());
        sysArgument.setValue(argumentAddReqDTO.getValue());
        if (StringUtils.isNotBlank(argumentAddReqDTO.getRemark())) {
            sysArgument.setRemark(argumentAddReqDTO.getRemark());
        }
        sysArgumentMapper.insert(sysArgument);
        // 3 返回结果
        return sysArgument.getId();
    }



    /**
     * 查询参数列表
     * @param argumentListReqDTO 查询参数DTO
     * @return BasePageVO
     */
    @Override
    public BasePageVO<ArgumentVO> list(ArgumentListReqDTO argumentListReqDTO) {
        // 1 先创建返回结果对象接受查询到的结果
        BasePageVO<ArgumentVO> result = new BasePageVO<>();
        // 2 执行查询逻辑, 如果 if 都不执行则返回全部数据
        LambdaQueryWrapper<SysArgument> queryWrapper = new LambdaQueryWrapper<>();
        // 3 业务主键不为空
        if (StringUtils.isNotBlank(argumentListReqDTO.getConfigKey())) {
            queryWrapper.eq(SysArgument::getConfigKey, argumentListReqDTO.getConfigKey());
        }
        // 4 参数名称不为空, 右模糊查询
        if (StringUtils.isNotBlank(argumentListReqDTO.getName())) {
            queryWrapper.likeRight(SysArgument::getName, argumentListReqDTO.getName());
        }

        // 5 进行分页查询, 配置分页参数，从 ArgumentListReqDTO 继承的 BasePageReqDTO 中拿取分页参数
        Page<SysArgument> page = sysArgumentMapper.selectPage(new Page<>(argumentListReqDTO.getPageNo().longValue()
                , argumentListReqDTO.getPageSize().longValue()), queryWrapper);
        // 6 查询到的结果, 把 sysArgument 转为 ArgumentVO 实体类, 包装成 List 赋值给result
        List<ArgumentVO> list = new ArrayList<>();
        for (SysArgument sysArgument : page.getRecords()) {
            ArgumentVO argumentVO = new ArgumentVO();
            BeanUtils.copyProperties(sysArgument, argumentVO);
            list.add(argumentVO);
        }
        result.setTotals((int) page.getTotal());
        result.setTotalPages((int) page.getPages());
        result.setList(list);
        return result;
    }

    /**
     * 编辑参数
     * @param argumentEditReqDTO 编辑参数DTO
     * @return Long
     */
    @Override
    public Long edit(ArgumentEditReqDTO argumentEditReqDTO) {
        // 1 判断参数是否存在
        SysArgument sysArgument = sysArgumentMapper.selectOne(new LambdaQueryWrapper<SysArgument>()
                .eq(SysArgument::getConfigKey, argumentEditReqDTO.getConfigKey())
        );
        // 2 根据1的查询结果判空处理
        if (sysArgument == null) {
            throw new ServiceException("参数不存在",ResultCode.INVALID_REGION.getCode());
        }
        // 3 做唯一性参数名称(name)校验, configKEy 不同 name 是否有相同的
        if (sysArgumentMapper.selectOne(new LambdaQueryWrapper<SysArgument>()
                .eq(SysArgument::getName, argumentEditReqDTO.getName())
                .ne(SysArgument::getConfigKey, argumentEditReqDTO.getConfigKey())
        ) != null) {
            throw new ServiceException("参数名称存在冲突",ResultCode.INVALID_REGION.getCode());
        }

        // 4 根据3的结果判空处理
        sysArgument.setName(argumentEditReqDTO.getName());
        sysArgument.setValue(argumentEditReqDTO.getValue());
        if (StringUtils.isNotBlank(sysArgument.getRemark())) {
            sysArgument.setRemark(sysArgument.getRemark());
        }
        sysArgumentMapper.updateById(sysArgument);
        return sysArgument.getId();
    }


    /**
     * 根据参数键查询参数对象
     * @param configKey 参数键
     * @return 参数对象
     */
    @Override
    public ArgumentDTO getByConfigKey(String configKey) {
        // 1 根据参数业务主键查询参数对象
        SysArgument sysArgument = sysArgumentMapper.selectOne(new LambdaQueryWrapper<SysArgument>()
                .eq(SysArgument::getConfigKey, configKey));
        // 2 做对象转换
        if (sysArgument != null) {
            ArgumentDTO argumentDTO = new ArgumentDTO();
            BeanUtils.copyProperties(sysArgument, argumentDTO);
            return argumentDTO;
        }
        return null;
    }

    /**
     * 根据多个参数键查询多个参数对象
     * @param configKeys 多个参数键
     * @return 多个参数对象
     */
    @Override
    public List<ArgumentDTO> getByConfigKeys(List<String> configKeys) {
        // 1 根据多个参数业务主键查询多个参数对象
        List<SysArgument> sysArguments = sysArgumentMapper.selectList(new LambdaQueryWrapper<SysArgument>().in(SysArgument::getConfigKey, configKeys));
        // 2 做对象转换
        if (!sysArguments.isEmpty()) {
            List<ArgumentDTO> result = new ArrayList<>();
            for (SysArgument sysArgument : sysArguments) {
                ArgumentDTO argumentDTO = new ArgumentDTO();
                BeanUtils.copyProperties(sysArgument, argumentDTO);
                result.add(argumentDTO);
            }
            return result;
        }
        return null;
    }


}
