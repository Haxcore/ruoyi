package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.YearlyPlan;
import com.supcon.ots.plan.domain.vo.YearlyPlanVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 年度计划Mapper接口
 *
 * @author 张卫东
 * @date 2024-03-27
 */
@Mapper
public interface YearlyPlanMapper extends BaseMapperPlus<YearlyPlan, YearlyPlanVo> {

}
