package com.supcon.ots.plan.domain.bo;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProjectInfoSearchBo {

    /**
     * 年度计划id
     */
    @NotNull(message = "年度计划id不能为空")
    private Long yearlyPlanId;

    /**
     * 培训项目名称
     */
    private String projectName;


    /**
     * 分类 0实训 1理论培训
     */
    private String projectType;


    /**
     * 项目LD
     */
    private Long projectLeader;
}
