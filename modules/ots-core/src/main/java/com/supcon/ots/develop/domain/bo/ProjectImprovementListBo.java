package com.supcon.ots.develop.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.develop.domain.ProjectImprovementList;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目改善清单业务对象 ots_project_improvement_list
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ProjectImprovementList.class, reverseConvertGenerate = false)
public class ProjectImprovementListBo extends BaseEntity {

    /**
     * 项目改善清单id
     */
    @NotNull(message = "项目改善清单id不能为空", groups = { EditGroup.class })
    private Long projectImprovementId;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空", groups = { AddGroup.class })
    private Long projectId;

    /**
     * 项目大纲id
     */
    @NotNull(message = "项目大纲id不能为空", groups = { AddGroup.class })
    private Long projectOutlineId;

    /**
     * 改善内容
     */
    @NotBlank(message = "改善内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String improvementContent;

    /**
     * 提交人
     */
    @NotNull(message = "提交人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String submitter;

    /**
     * 完成情况
     */
    @NotBlank(message = "完成情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private String completionSituation;

    /**
     * LD签名
     */
    @NotBlank(message = "LD签名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ldSignature;


}
