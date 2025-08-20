package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.YearlyPlanBo;
import com.supcon.ots.plan.domain.vo.YearlyPlanVo;

import java.util.Collection;
import java.util.List;

/**
 * 年度计划Service接口
 *
 * @author wave lau
 * @date 2024-03-27
 */
public interface IYearlyPlanService {

    /**
     * 查询年度计划
     */
    YearlyPlanVo queryById(Long planId);

    /**
     * 查询年度计划列表
     */
    TableDataInfo<YearlyPlanVo> queryPageList(YearlyPlanBo bo, PageQuery pageQuery);

    /**
     * 查询年度计划列表
     */
    List<YearlyPlanVo> queryList(YearlyPlanBo bo);

    /**
     * 新增年度计划
     */
    Boolean insertByBo(YearlyPlanBo bo);

    /**
     * 修改年度计划
     */
    Boolean updateByBo(YearlyPlanBo bo);

    /**
     * 校验并批量删除年度计划信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据年份获取项目信息详细信息
     * @param planYear
     * @return
     */
    YearlyPlanVo queryByYear(String planYear);
}
