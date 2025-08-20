package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 审批业务对象.
 */
@Data
public class ProjectApprovalBo {
    /**
     * 年度计划id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 审批意见
     */
    @NotBlank(message = "审批意见不能为空")
    private String approvalOptions;
}
