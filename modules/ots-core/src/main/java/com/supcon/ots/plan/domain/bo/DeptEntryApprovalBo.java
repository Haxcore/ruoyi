package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeptEntryApprovalBo {

    /**
     * 部门报名表id
     */
    @NotNull(message = "部门报名表id不能为空")
    private Long entryId;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

    /**
     * 审批类型
     */
    @NotNull(message = "审批类型不能为空")
    private Integer approvalType;

    /**
     * 项目实施id
     */
    @NotNull(message = "项目实施id不能为空")
    private Long projectImplementId;

    /**
     * 审批意见
     */
    private String approvalOptions;
}
