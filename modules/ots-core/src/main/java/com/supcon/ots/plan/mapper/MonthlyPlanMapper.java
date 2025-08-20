package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.MonthlyPlan;
import com.supcon.ots.plan.domain.vo.MonthlyPlanVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 月度计划Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-23
 */
@Mapper
public interface MonthlyPlanMapper extends BaseMapperPlus<MonthlyPlan, MonthlyPlanVo> {

}
