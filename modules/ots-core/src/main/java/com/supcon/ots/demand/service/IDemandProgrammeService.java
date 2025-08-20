package com.supcon.ots.demand.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.demand.domain.bo.DemandProgrammeBo;
import com.supcon.ots.demand.domain.vo.DemandProgrammeVo;

import java.util.Collection;
import java.util.List;

/**
 * 需求方案Service接口
 *
 * @author 张卫东
 * @date 2024-04-19
 */
public interface IDemandProgrammeService {

    /**
     * 查询需求方案
     */
    DemandProgrammeVo queryById(Long programmeId);

    /**
     * 查询需求方案列表
     */
    TableDataInfo<DemandProgrammeVo> queryPageList(DemandProgrammeBo bo, PageQuery pageQuery);

    /**
     * 查询需求方案列表
     */
    List<DemandProgrammeVo> queryList(DemandProgrammeBo bo);

    /**
     * 新增需求方案
     */
    Boolean insertByBo(DemandProgrammeBo bo);

    /**
     * 修改需求方案
     */
    Boolean updateByBo(DemandProgrammeBo bo);

    /**
     * 校验并批量删除需求方案信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
