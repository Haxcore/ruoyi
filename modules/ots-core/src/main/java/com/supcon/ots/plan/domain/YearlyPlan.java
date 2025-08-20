package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 年度计划对象 yearly_plan
 *
 * @author 张卫东
 * @date 2024-03-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_yearly_plan")
public class YearlyPlan extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 年度计划id
     */
    @TableId(value = "plan_id")
    private Long planId;

    /**
     * 年度计划名称
     */
    private String planName;

    /**
     * 年度计划年份
     */
    private String planYear;

    /**
     * 年度计划编写人id
     */
    private Long writerId;

    /**
     * 备注
     */
    private String remark;

    /**
     * 计划状态 0待分配 1待完善 2待审批 3待修改 4待发布 5已发布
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
