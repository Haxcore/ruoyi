package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RejectBo {

    @NotNull(message = "表单id不能为空")
    private Long formId;

    @NotNull(message = "项目id不能为空")
    private Long projectId;

    @NotBlank(message = "驳回意见不能为空")
    private String message;
}
