package com.supcon.ots.develop.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.develop.domain.ProjectFocus;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目重点说明业务对象 ots_project_focus
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ProjectFocus.class, reverseConvertGenerate = false)
public class ProjectFocusBo extends BaseEntity {

    /**
     * 项目重点id
     */
    @NotNull(message = "项目重点id不能为空", groups = { EditGroup.class })
    private Long projectFocusId;

    /**
     * 项目大纲id
     */
    @NotNull(message = "项目大纲id不能为空", groups = { AddGroup.class })
    private Long projectOutlineId;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空", groups = { AddGroup.class })
    private Long projectId;


    /**
     * 说明
     */
    @NotBlank(message = "说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String explain;


}
