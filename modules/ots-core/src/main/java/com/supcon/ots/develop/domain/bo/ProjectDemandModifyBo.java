package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.ProjectBasicInfo;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
@AutoMapper(target = ProjectBasicInfo.class, reverseConvertGenerate = false)
public class ProjectDemandModifyBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 能力要求
     */
    private String requiredAbility;

    /**
     * 现有能力
     */
    private String existingAbility;

    /**
     * 能力差距
     */
    private String abilityGap;

    /**
     * 培训目标
     */
    private String trainingTarget;

}
