package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.ProjectOutline;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目大纲业务对象 ots_project_outline
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Data
@EqualsAndHashCode
@AutoMapper(target = ProjectOutline.class, reverseConvertGenerate = false)
public class ProjectOutlineBo{

    /**
     * 项目Id
     */
    @NotNull(message = "项目大纲id不能为空")
    private Long projectId;

    /**
     * 项目大纲id
     */
    @NotNull(message = "项目大纲id不能为空")
    private Long projectOutlineId;

    /**
     * 项目需求类型
     */
    @NotBlank(message = "项目需求类型不能为空")
    private String projectDemandType;

    /**
     * 情况概述
     */
    @NotBlank(message = "情况概述不能为空")
    private String situationOverview;

    /**
     * 补充事项说明
     */
    private String replenishItem;

}
