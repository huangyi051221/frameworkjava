package com.huangyi.adminservice.map.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.huangyi.adminservice.map.domain.dto.SysRegionDTO;
import com.huangyi.adminservice.map.domain.entity.SysRegion;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * sys_region表的mapper
 */
@Mapper
public interface RegionMapper extends BaseMapper<SysRegion> {
    /**
     * 获取全量区域信息
     * @return 返回区域列表
     */
    List<SysRegion> selectAllRegion();


}
