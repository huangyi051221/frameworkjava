package com.huangyi.adminservice.config.service.impl;


import com.alibaba.nacos.shaded.com.google.common.collect.Maps;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huangyi.adminapi.config.domain.dto.*;
import com.huangyi.adminapi.config.domain.vo.DictionaryDataVo;
import com.huangyi.adminapi.config.domain.vo.DictionaryTypeVO;
import com.huangyi.adminservice.config.domain.entity.SysDictionaryData;
import com.huangyi.adminservice.config.domain.entity.SysDictionaryType;
import com.huangyi.adminservice.config.mapper.SysDictionaryDataMapper;
import com.huangyi.adminservice.config.mapper.SysDictionaryTypeMapper;
import com.huangyi.adminservice.config.service.ISysDictionaryService;
import com.huangyi.commoncore.utils.BeanCopyUtil;
import com.huangyi.commondomain.domain.ResultCode;
import com.huangyi.commondomain.domain.vo.BasePageVO;
import com.huangyi.commondomain.exception.ServiceException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * 字典服务 实现类
 */
@Service
public class SysDictionaryTypeImpl implements ISysDictionaryService {
    /**
     * 字典类型接口服务类
     */
    @Autowired
    private SysDictionaryTypeMapper sysDictionaryTypeMapper;
    /**
     * 字典数据接口服务类
     */
    @Autowired
    private SysDictionaryDataMapper sysDictionaryDataMapper;

    /**
     * 新增字典类型
     * @param dictionaryTypeWriteReqDTO 新增字典类型DTO
     * @return Long
     */
    @Override
    public Long addType(DictionaryTypeWriteReqDTO dictionaryTypeWriteReqDTO) {
        // 构建 LambdaQueryWrapper 查询器
        LambdaQueryWrapper<SysDictionaryType> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(SysDictionaryType::getId)
                .eq(SysDictionaryType::getTypeKey, dictionaryTypeWriteReqDTO.getTypeKey())
                .eq(SysDictionaryType::getValue, dictionaryTypeWriteReqDTO.getValue());
        SysDictionaryType sysDictionaryType = sysDictionaryTypeMapper.selectOne(queryWrapper);
        // 判断是 typeKey or value 是否存在
        if (sysDictionaryType != null) {
            throw new ServiceException("字典类型键或值已经存在", ResultCode.INVALID_REGION.getCode());

        }
        // 构造 SysDictionaryType 实例
        SysDictionaryType dictionaryType = new SysDictionaryType();
        dictionaryType.setTypeKey(dictionaryTypeWriteReqDTO.getTypeKey());
        dictionaryType.setValue(dictionaryTypeWriteReqDTO.getValue());
        if(!StringUtils.isNotBlank(dictionaryType.getRemark())){
            dictionaryType.setRemark(dictionaryType.getRemark());
        }
        //插入数据库
        sysDictionaryTypeMapper.insert(dictionaryType);
        return dictionaryType.getId();
    }

    /**
     * 字典类型列表
     * @param dictionaryTypeListReqDTO 字典类型列表DTO
     * @return BasePageVO
     */
    @Override
    public BasePageVO<DictionaryTypeVO> listType(DictionaryTypeListReqDTO dictionaryTypeListReqDTO) {
        //构建响应实体类
        BasePageVO<DictionaryTypeVO> result = new BasePageVO<>();
        //根据条件设置 LambdaQueryWrapper
        LambdaQueryWrapper<SysDictionaryType> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(dictionaryTypeListReqDTO.getTypeKey())) {
            queryWrapper.eq(SysDictionaryType::getTypeKey, dictionaryTypeListReqDTO.getTypeKey());
        }
        if (StringUtils.isNotBlank(dictionaryTypeListReqDTO.getValue())) {
            queryWrapper.likeRight(SysDictionaryType::getValue, dictionaryTypeListReqDTO.getValue());
        }
        // Page total、size类型为long，需要转型
        Page<SysDictionaryType> page = sysDictionaryTypeMapper.selectPage(
                new Page<>(dictionaryTypeListReqDTO.getPageNo().longValue(),dictionaryTypeListReqDTO.getPageSize().longValue())
                , queryWrapper
        );
        // SysDictionaryType 转 DictionaryTypeVO 响应类
        List<DictionaryTypeVO> list = new ArrayList<>();
        for (SysDictionaryType sysDictionaryType : page.getRecords()) {
            DictionaryTypeVO dictionaryTypeVO = new DictionaryTypeVO();
            BeanCopyUtil.copyProperties(sysDictionaryType, dictionaryTypeVO);
            list.add(dictionaryTypeVO);
        }
        //page.getTotal page.getPages() 返回结果为 long, 需要转型
        result.setTotals(((Long)page.getTotal()).intValue());
        result.setTotalPages(((Long)page.getPages()).intValue());
        result.setList(list);
        return result;


    }

    /**
     * 编辑字典类型
     * @param dictionaryTypeWriteReqDTO 编辑字典类型DTO
     * @return Long
     */
    @Override
    public Long editType(DictionaryTypeWriteReqDTO dictionaryTypeWriteReqDTO) {
        // 查询字典类型存在与否
        SysDictionaryType sysDictionaryType = sysDictionaryTypeMapper.selectOne(new LambdaQueryWrapper<SysDictionaryType>().eq(SysDictionaryType::getTypeKey
                , dictionaryTypeWriteReqDTO.getTypeKey()));
        if (sysDictionaryType == null) {
            throw new ServiceException("字典类型不存在",ResultCode.INVALID_REGION.getCode());
        }
        // 字典类型存在, value 重复
        if (sysDictionaryTypeMapper.selectOne(new LambdaQueryWrapper<SysDictionaryType>()
                .ne(SysDictionaryType::getTypeKey, dictionaryTypeWriteReqDTO.getTypeKey())
                .eq(SysDictionaryType::getValue, dictionaryTypeWriteReqDTO.getValue())
        ) != null) {
            throw new ServiceException("字典类型名称已存在",ResultCode.INVALID_REGION.getCode());
        }
        // 字典类型存在, value 不重复
        sysDictionaryType.setValue(dictionaryTypeWriteReqDTO.getValue());
        sysDictionaryType.setRemark(dictionaryTypeWriteReqDTO.getRemark());
        sysDictionaryTypeMapper.updateById(sysDictionaryType);
        return sysDictionaryType.getId();
    }


    /**
     * 添加字典数据
     * @param dictionaryDataAddReqDTO 添加字典数据DTO
     * @return Long
     */
    @Override
    public Long addData(DictionaryDataAddReqDTO dictionaryDataAddReqDTO) {
        // 查询字典类型存在与否
        if (sysDictionaryTypeMapper.selectOne(new LambdaQueryWrapper<SysDictionaryType>().eq(SysDictionaryType::getTypeKey
                , dictionaryDataAddReqDTO.getTypeKey())) == null) {
            throw new ServiceException("字典类型不存在",ResultCode.INVALID_REGION.getCode());
        }
        // 根据传入参数查询 字典数据 dataKey or value 是否存在
        SysDictionaryData sysDictionaryData = sysDictionaryDataMapper.selectOne(new LambdaQueryWrapper<SysDictionaryData>()
                .eq(SysDictionaryData::getValue, dictionaryDataAddReqDTO.getValue())
                .or()
                .eq(SysDictionaryData::getDataKey, dictionaryDataAddReqDTO.getDataKey())
        );
        // 字典数据 dataKey or value 存在报错
        if (sysDictionaryData != null) {
            throw new ServiceException("字典数据键或值已存在",ResultCode.INVALID_REGION.getCode());
        }
        // 构造 sysDictionaryData 实例
        sysDictionaryData = new SysDictionaryData();
        sysDictionaryData.setDataKey(dictionaryDataAddReqDTO.getDataKey());
        sysDictionaryData.setTypeKey(dictionaryDataAddReqDTO.getTypeKey());
        sysDictionaryData.setValue(dictionaryDataAddReqDTO.getValue());
        if (dictionaryDataAddReqDTO.getSort() != null) {
            sysDictionaryData.setSort(dictionaryDataAddReqDTO.getSort());
        }
        if (StringUtils.isNotBlank(dictionaryDataAddReqDTO.getRemark())) {
            sysDictionaryData.setRemark(dictionaryDataAddReqDTO.getRemark());
        }
        // 插入数据库
        sysDictionaryDataMapper.insert(sysDictionaryData);
        return sysDictionaryData.getId();
    }

    /**
     * 查看字典数据
     * @param dictionaryDataListReqDTO 字典数据列表DTO
     * @return BasePageVO
     */
    @Override
    public BasePageVO<DictionaryDataVo> listData(DictionaryDataListReqDTO dictionaryDataListReqDTO) {
        BasePageVO<DictionaryDataVo> result = new BasePageVO<>();
        LambdaQueryWrapper<SysDictionaryData> queryWrapper = new LambdaQueryWrapper<>();
        // 根据字典数据的存储字典类型 typeKey 查询
        queryWrapper.eq(SysDictionaryData::getTypeKey, dictionaryDataListReqDTO.getTypeKey());
        // 字典数据的 value 非必传, 进行判断是否传了入参数
        if (StringUtils.isNotBlank(dictionaryDataListReqDTO.getValue())) {
            // value 右模糊查询
            queryWrapper.likeRight(SysDictionaryData::getValue, dictionaryDataListReqDTO.getValue());
        }
        // 根据 sort 排, 表设计 sort 非必传，默认为1
        queryWrapper.orderByAsc(SysDictionaryData::getSort);
        // sort 一样时根据 id 排
        queryWrapper.orderByAsc(SysDictionaryData::getId);
        Page<SysDictionaryData> page = sysDictionaryDataMapper.selectPage(
                new Page<>(dictionaryDataListReqDTO.getPageNo().longValue(), dictionaryDataListReqDTO.getPageSize().longValue()),
                queryWrapper
        );

        //返回的是 基本类型 long，它不可能为 null, 所以这里不会有 空指针风险
        // 把 sysDictionaryData 转成 DictionaryDataVo
        List<DictionaryDataVo> list = new ArrayList<>();
        for (SysDictionaryData sysDictionaryData : page.getRecords()) {
            DictionaryDataVo dictionaryDataVo = new DictionaryDataVo();
            BeanUtils.copyProperties(sysDictionaryData, dictionaryDataVo);
            list.add(dictionaryDataVo);
        }
        // 设置返回参数
        result.setTotals(((Long)page.getTotal()).intValue());
        result.setTotalPages(((Long)page.getPages()).intValue());
        result.setList(list);
        return result;
    }


    /**
     * 编辑字典数据
     * @param dictionaryDataEditReqDTO 编辑字典数据DTO
     * @return Long
     */
    @Override
    public Long editData(DictionaryDataEditReqDTO dictionaryDataEditReqDTO) {
        SysDictionaryData sysDictionaryData = sysDictionaryDataMapper.selectOne(new LambdaQueryWrapper<SysDictionaryData>().eq(SysDictionaryData::getDataKey
                , dictionaryDataEditReqDTO.getDataKey()));
        // 判断字典数据是否传参
        if (sysDictionaryData == null) {
            throw new ServiceException("字典数据不存在",ResultCode.INVALID_REGION.getCode());
        }
        // 判断字典数据名称是否唯一
        if (sysDictionaryDataMapper.selectOne(new LambdaQueryWrapper<SysDictionaryData>().ne(SysDictionaryData::getDataKey, dictionaryDataEditReqDTO.getDataKey()).eq(SysDictionaryData::getValue, dictionaryDataEditReqDTO.getValue())) != null) {
            throw new ServiceException("字典数据名称已存在",ResultCode.INVALID_REGION.getCode());
        }
        // value 为必传参数, sort or remark 非必传参数, 通过判断确定
        sysDictionaryData.setValue(dictionaryDataEditReqDTO.getValue());
        if (dictionaryDataEditReqDTO.getSort() != null) {
            sysDictionaryData.setSort(dictionaryDataEditReqDTO.getSort());
        }
        if (StringUtils.isNotBlank(dictionaryDataEditReqDTO.getRemark())) {
            sysDictionaryData.setRemark(dictionaryDataEditReqDTO.getRemark());
        }
        sysDictionaryDataMapper.updateById(sysDictionaryData);
        return sysDictionaryData.getId();
    }

    /**
     * 获取某个字典类型下的所有字典数据
     * @param typeKey 字典类型键
     * @return 字典数据全量列表
     */
    @Override
    public List<DictionaryDataDTO> selectDictDataByType(String typeKey) {
        // 查询数据
        List<SysDictionaryData> list = sysDictionaryDataMapper.selectList(new LambdaQueryWrapper<SysDictionaryData>()
                .eq(SysDictionaryData::getTypeKey, typeKey));
        // SysDictionaryData 转 DictionaryDataDTO 实体类
        List<DictionaryDataDTO> result = new ArrayList<>();
        for (SysDictionaryData sysDictionaryData : list) {
            DictionaryDataDTO dictionaryDataDTO = new DictionaryDataDTO();
            BeanUtils.copyProperties(sysDictionaryData, dictionaryDataDTO);
            result.add(dictionaryDataDTO);
        }
        return result;
    }


    /**
     * 获取多个字典类型下的所有字典数据
     * @param typeKeys 字典类型键列表
     * @return 哈希  字典类型键->字典数据列表
     */
    @Override
    public Map<String, List<DictionaryDataDTO>> selectDictDataByTypes(List<String> typeKeys) {
        // 1 先把所有的字典数据查询出来
        List<SysDictionaryData> list = sysDictionaryDataMapper.selectList(new LambdaQueryWrapper<SysDictionaryData>()
                .in(SysDictionaryData::getTypeKey, typeKeys));
        List<DictionaryDataDTO> result = new ArrayList<>();
        // 2 SysDictionaryData 转 DictionaryDataDTO 实体类
        for (SysDictionaryData sysDictionaryData : list) {
            DictionaryDataDTO dictionaryDataDTO = new DictionaryDataDTO();
            BeanUtils.copyProperties(sysDictionaryData, dictionaryDataDTO);
            result.add(dictionaryDataDTO);
        }
        // 3 把查询出来的结果封装成哈希映射的形式
        Map<String, List<DictionaryDataDTO>> map = Maps.newHashMap();
        for (DictionaryDataDTO dictionaryDataDTO : result) {
            List<DictionaryDataDTO> value;
            // 3 先判断当前 字典类型业务主键 列表 是否在哈希中
            if (map.get(dictionaryDataDTO.getTypeKey()) == null) {
                value = new ArrayList<>();
                // 添加元素 放入列表
                value.add(dictionaryDataDTO);
                map.put(dictionaryDataDTO.getTypeKey(), value);
            } else {
                // 4 当前 字典类型业务主键 列表 已经在哈希中
                // 获取列表 添加元素
                value = map.get(dictionaryDataDTO.getTypeKey());
                value.add(dictionaryDataDTO);
            }
        }
        return map;
    }

    /**
     * 根据字典数据业务主键获取字典数据对象
     * @param dataKey 字典数据业务主键
     * @return DictionaryDataDTO
     */
    @Override
    public DictionaryDataDTO getDicDataByKey(String dataKey) {
        // 1 根据字典数据业务主键查询字典数据表实体类对象
        SysDictionaryData sysDictionaryData = sysDictionaryDataMapper.selectOne(new LambdaQueryWrapper<SysDictionaryData>()
                .eq(SysDictionaryData::getDataKey, dataKey));
        // 2 做对象转换
        DictionaryDataDTO dictionaryDataDTO = new DictionaryDataDTO();
        BeanUtils.copyProperties(sysDictionaryData, dictionaryDataDTO);
        return dictionaryDataDTO;
    }

    /**
     * 根据多个字典数据业务主键获取多个字典数据对象
     * @param dataKeys 多个字典数据业务主键
     * @return List<DictionaryDataDTO>
     */

    @Override
    public List<DictionaryDataDTO> getDicDataByKeys(List<String> dataKeys) {
        // 1 根据字典数据业务主键列表查询字典数据表实体类对象列表
        List<SysDictionaryData> list = sysDictionaryDataMapper.selectList(new LambdaQueryWrapper<SysDictionaryData>()
                .in(SysDictionaryData::getDataKey, dataKeys));
        // 2 做列表的对象转换
        List<DictionaryDataDTO> result = new ArrayList<>();
        for (SysDictionaryData sysDictionaryData : list) {
            DictionaryDataDTO dictionaryDataDTO = new DictionaryDataDTO();
            BeanUtils.copyProperties(sysDictionaryData, dictionaryDataDTO);
            result.add(dictionaryDataDTO);
        }
        return result;
    }


}
