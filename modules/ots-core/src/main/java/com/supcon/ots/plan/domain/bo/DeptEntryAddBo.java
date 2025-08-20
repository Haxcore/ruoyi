package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeptEntryAddBo {

    /**
     * 部门报名表id
     */
    @NotNull(message = "部门报名表id不能为空")
    Long entryId;

    /**
     * 用户ids
     */
    @NotBlank(message = "用户ids不能为空")
    String userIds;
}
