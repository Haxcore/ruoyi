package com.supcon.ots.plan.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.plan.domain.MonthlyPlan;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 月度计划业务对象 ots_monthly_plan
 *
 * @author 张卫东
 * @date 2024-04-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = MonthlyPlan.class, reverseConvertGenerate = false)
public class MonthlyPlanBo extends BaseEntity {

    /**
     * 月度计划id
     */
    private Long planId;

    /**
     * 月度计划名称
     */
    private String planName;

    /**
     * 月度计划年份
     */
    private String planYear;

    /**
     * 月度计划月份
     */
    private String planMonth;

    /**
     * 年度计划编写人id
     */
    private Long writerId;

    /**
     * 备注
     */
    private String remark;


}
