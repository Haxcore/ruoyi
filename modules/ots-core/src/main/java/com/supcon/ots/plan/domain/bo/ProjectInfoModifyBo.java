package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProjectInfoModifyBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 专业
     */
    @NotBlank(message = "专业不能为空")
    private String subject;

    /**
     * 培训项目名称
     */
    @NotBlank(message = "培训项目不能为空")
    private String projectName;

    /**
     * 项目LD
     */
    @NotNull(message = "项目LD不能为空")
    private Long projectLeader;
}
