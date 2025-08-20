package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 月度计划对象 ots_monthly_plan
 *
 * @author 张卫东
 * @date 2024-04-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_monthly_plan")
public class MonthlyPlan extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 月度计划id
     */
    @TableId(value = "plan_id")
    private Long planId;

    /**
     * 年度计划id
     */
    private Long yearlyPlanId;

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

    /**
     * 计划状态 0待编辑 1待审批 2待修改 3已发布 4已发布
     */
    private String planStatus;

    /**
     * 表单id
     */
    private Long formId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
