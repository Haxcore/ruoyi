package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EntryUserAddBo {

    /**
     * 实施记录id
     */
    @NotNull(message = "实施记录id不能为空")
    private Long projectImplementId;

    /**
     * 学员id
     */
    @NotBlank(message = "学员id")
    private String userIds;
}
