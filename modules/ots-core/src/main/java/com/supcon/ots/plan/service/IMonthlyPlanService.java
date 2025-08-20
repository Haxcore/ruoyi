package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.MonthlyPlanBo;
import com.supcon.ots.plan.domain.vo.MonthlyPlanVo;

import java.util.Collection;
import java.util.List;

/**
 * 月度计划Service接口
 *
 * @author 张卫东
 * @date 2024-04-23
 */
public interface IMonthlyPlanService {

    /**
     * 查询月度计划
     */
    MonthlyPlanVo queryById(Long planId);

    /**
     * 查询月度计划列表
     */
    TableDataInfo<MonthlyPlanVo> queryPageList(MonthlyPlanBo bo, PageQuery pageQuery);

    /**
     * 查询月度计划列表
     */
    List<MonthlyPlanVo> queryList(MonthlyPlanBo bo);

    /**
     * 新增月度计划
     */
    Boolean insertByBo(MonthlyPlanBo bo);

    /**
     * 修改月度计划
     */
    Boolean updateByBo(MonthlyPlanBo bo);

    /**
     * 校验并批量删除月度计划信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
