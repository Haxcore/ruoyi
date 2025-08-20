package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EntryUserReplaceBo {

    /**
     * 实施记录id
     */
    @NotNull(message = "实施记录id不能为空")
    private Long projectImplementId;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

    /**
     * 原学员id
     */
    @NotNull(message = "原学员id不能为空")
    private Long sourceUserId;

    /**
     * 替换的学员id
     */
    @NotNull(message = "替换的学员id")
    private Long replaceUserId;
}
