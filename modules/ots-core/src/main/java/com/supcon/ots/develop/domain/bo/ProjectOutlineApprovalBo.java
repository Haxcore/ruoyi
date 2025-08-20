package com.supcon.ots.develop.domain.bo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 审批业务对象.
 */
@Data
public class ProjectOutlineApprovalBo {
    /**
     * 年度计划id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectOutlineId;

    /**
     * 审批类型
     */
    @NotNull(message = "审批类型不能为空")
    private Integer approvalType;

    /**
     * 审批意见
     */
    private ProjectOutlineApprovalOpinions approvalOpinions;
}
