package com.huangyi.adminservice.config.controller;


import com.huangyi.adminapi.config.domain.dto.*;
import com.huangyi.adminapi.config.domain.vo.DictionaryDataVo;
import com.huangyi.adminapi.config.domain.vo.DictionaryTypeVO;
import com.huangyi.adminservice.config.service.ISysDictionaryService;
import com.huangyi.commondomain.domain.R;
import com.huangyi.commondomain.domain.vo.BasePageVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 字典服务相关接口
 */
@RestController
@Slf4j
public class DictionaryController {
    @Resource
    private ISysDictionaryService sysDictionaryService;


    /**
     * 新增字典类型
     * @param dictionaryTypeWriteReqDTO 新增字典类型DTO
     * @return Long
     */
    @PostMapping("/dictionary_type/add")
    public R<Long> addType(@RequestBody @Validated DictionaryTypeWriteReqDTO dictionaryTypeWriteReqDTO) {
        Long result = sysDictionaryService.addType(dictionaryTypeWriteReqDTO);
        return R.ok(result);
    }
    /**
     * 字典类型列表
     * @param dictionaryTypeListReqDTO 字典类型列表DTO
     * @return BasePageVO
     */
    @GetMapping("/dictionary_type/list")
    public R<BasePageVO<DictionaryTypeVO>> listType(DictionaryTypeListReqDTO dictionaryTypeListReqDTO){
        BasePageVO<DictionaryTypeVO> result = sysDictionaryService.listType(dictionaryTypeListReqDTO);
        return R.ok(result);
    }

    /**
     * 编辑字典类型
     * @param dictionaryTypeWriteReqDTO 编辑字典类型DTO
     * @return Long
     */
    @PostMapping("/dictionary_type/edit")
    public R<Long> editType(@RequestBody @Validated DictionaryTypeWriteReqDTO dictionaryTypeWriteReqDTO) {
        return R.ok(sysDictionaryService.editType(dictionaryTypeWriteReqDTO));
    }


    /**
     * 新增字典数据
     * @param dictionaryDataAddReqDTO 新增字典数据DTO
     * @return Long
     */
    @PostMapping("/dictionary_data/add")
    public R<Long> addData(@RequestBody @Validated DictionaryDataAddReqDTO dictionaryDataAddReqDTO) {
        return R.ok(sysDictionaryService.addData(dictionaryDataAddReqDTO));
    }


    /**
     * 字典数据列表
     * @param dictionaryDataListReqDTO 字典数据列表DTO
     * @return BasePageVO
     */
    @GetMapping("/dictionary_data/list")
    public R<BasePageVO<DictionaryDataVo>> listData(@Validated DictionaryDataListReqDTO dictionaryDataListReqDTO) {
        return R.ok(sysDictionaryService.listData(dictionaryDataListReqDTO));
    }

    /**
     * 编辑字典数据
     * @param dictionaryDataEditReqDTO 编辑字典数据DTO
     * @return Long
     */
    @PostMapping("/dictionary_data/edit")
    public R<Long> editData(@RequestBody @Validated DictionaryDataEditReqDTO dictionaryDataEditReqDTO) {
        return R.ok(sysDictionaryService.editData(dictionaryDataEditReqDTO));
    }

}
