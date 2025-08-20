package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 项目信息新增BO.
 */
@Data
public class ProjectInfoAddBo {

    /**
     * 项目名
     */
    @NotBlank(message = "项目名称不能为空")
    private String projectName;

    /**
     * 年度计划id
     */
    @NotNull(message = "年度计划id不能为空")
    private Long yearlyPlanId;

    /**
     * 专业不能为空
     */
    @NotNull(message = "项目专业不能为空")
    private String subject;
}
