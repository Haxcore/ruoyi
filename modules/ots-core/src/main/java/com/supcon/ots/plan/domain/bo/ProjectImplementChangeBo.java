package com.supcon.ots.plan.domain.bo;

import com.supcon.ots.plan.domain.ProjectImplement;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目实施业务对象 ots_project_implement
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@Data
@EqualsAndHashCode
@AutoMapper(target = ProjectImplement.class, reverseConvertGenerate = false)
public class ProjectImplementChangeBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 变更类型
     */
    @NotBlank(message = "变更类型不能为空")
    private String changeType;

    /**
     * 变更理由
     */
    @NotBlank(message = "变更理由不能为空")
    private String changeReason;

    /**
     * 讲师id
     */
//    @NotNull(message = "讲师id不能为空")
    private String teachers;

    /**
     * 实施月份
     */
    private String implementMonth;

    /**
     * 当前年月 yyyy-MM
     */
    @NotBlank(message = "当前年月不能为空")
    private String currentYearMonth;


}
