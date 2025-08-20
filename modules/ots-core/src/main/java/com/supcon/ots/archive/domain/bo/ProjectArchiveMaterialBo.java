package com.supcon.ots.archive.domain.bo;

import com.supcon.ots.archive.domain.ProjectArchiveMaterial;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 项目归档资料业务对象 ots_project_archive_material
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ProjectArchiveMaterial.class, reverseConvertGenerate = false)
public class ProjectArchiveMaterialBo extends BaseEntity {

    /**
     * 项目归档id
     */
    @NotNull(message = "项目归档id不能为空", groups = { EditGroup.class })
    private Long archivesId;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectId;

    /**
     * 归档号
     */
    @NotBlank(message = "归档号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String archiveNo;

    /**
     * 资料名
     */
    @NotBlank(message = "资料名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String materialName;

    /**
     * 归档时间
     */
    @NotNull(message = "归档时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date archiveTime;

    /**
     * 附件数量
     */
    @NotNull(message = "附件数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long materialNumber;

    /**
     * 培训需求及实施计划
     */
    @NotBlank(message = "培训需求及实施计划不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingDemand;

    /**
     * 项目变更说明
     */
    @NotBlank(message = "项目变更说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingProjectChange;

    /**
     * 项目实施通知
     */
    @NotBlank(message = "项目实施通知不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingImplementNotice;

    /**
     * 培训教材
     */
    @NotBlank(message = "培训教材不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingMaterial;

    /**
     * 培训签到表
     */
    @NotBlank(message = "培训签到表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingSignInSheet;

    /**
     * 考核资料
     */
    @NotBlank(message = "考核资料不能为空", groups = { AddGroup.class, EditGroup.class })
    private String assessmentMaterial;

    /**
     * 培训成绩单
     */
    @NotBlank(message = "培训成绩单不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingTranscripts;

    /**
     * 培讲师登记表
     */
    @NotBlank(message = "培讲师登记表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingTeacherRecord;

    /**
     * 培训项目问卷
     */
    @NotBlank(message = "培训项目问卷不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingQuestionnaire;

    /**
     * 培训项目评估报告
     */
    @NotBlank(message = "培训项目评估报告不能为空", groups = { AddGroup.class, EditGroup.class })
    private String assessmentReport;

    /**
     * 培训照片或录像
     */
    @NotBlank(message = "培训照片或录像不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingPhotos;

    /**
     * 培训项目大纲审核表
     */
    @NotBlank(message = "培训项目大纲审核表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String projectOutlineApproval;

    /**
     * 培训项目大纲改善表
     */
    @NotBlank(message = "培训项目大纲改善表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String projectOutlineImprove;

    /**
     * 培训课程大纲审核表
     */
    @NotBlank(message = "培训课程大纲审核表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseOutlineApproval;

    /**
     * 培训课程大纲改善表
     */
    @NotBlank(message = "培训课程大纲改善表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseOutlineImprove;

    /**
     * 培训项目清单
     */
    @NotBlank(message = "培训项目清单不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingProjectList;

    /**
     * 培训合同
     */
    @NotBlank(message = "培训合同不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainingContract;

    /**
     * 其他材料
     */
    @NotBlank(message = "其他材料不能为空", groups = { AddGroup.class, EditGroup.class })
    private String otherMaterial;


}
