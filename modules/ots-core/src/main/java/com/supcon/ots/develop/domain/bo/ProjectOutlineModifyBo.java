package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.ProjectBasicInfo;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
@AutoMapper(target = ProjectBasicInfo.class, reverseConvertGenerate = false)
public class ProjectOutlineModifyBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 项目需求类型
     */
    private String projectDemandType;

    /**
     * 情况概述
     */
    private String situationOverview;

    /**
     * 补充事项说明
     */
    private String replenishItem;

}
