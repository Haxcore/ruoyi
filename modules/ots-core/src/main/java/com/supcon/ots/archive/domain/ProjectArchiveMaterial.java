package com.supcon.ots.archive.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 项目归档资料对象 ots_project_archive_material
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_archive_material")
public class ProjectArchiveMaterial extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目归档id
     */
    @TableId(value = "archives_id")
    private Long archivesId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 归档号
     */
    private String archiveNo;

    /**
     * 资料名
     */
    private String materialName;

    /**
     * 归档时间
     */
    private Date archiveTime;

    /**
     * 附件数量
     */
    private Integer materialNumber;

    /**
     * 培训需求及实施计划
     */
    private String trainingDemand;

    /**
     * 项目变更说明
     */
    private String trainingProjectChange;

    /**
     * 项目实施通知
     */
    private String trainingImplementNotice;

    /**
     * 培训教材
     */
    private String trainingMaterial;

    /**
     * 培训签到表
     */
    private String trainingSignInSheet;

    /**
     * 考核资料
     */
    private String assessmentMaterial;

    /**
     * 培训成绩单
     */
    private String trainingTranscripts;

    /**
     * 培讲师登记表
     */
    private String trainingTeacherRecord;

    /**
     * 培训项目问卷
     */
    private String trainingQuestionnaire;

    /**
     * 培训项目评估报告
     */
    private String assessmentReport;

    /**
     * 培训照片或录像
     */
    private String trainingPhotos;

    /**
     * 培训项目大纲审核表
     */
    private String projectOutlineApproval;

    /**
     * 培训项目大纲改善表
     */
    private String projectOutlineImprove;

    /**
     * 培训课程大纲审核表
     */
    private String courseOutlineApproval;

    /**
     * 培训课程大纲改善表
     */
    private String courseOutlineImprove;

    /**
     * 培训项目清单
     */
    private String trainingProjectList;

    /**
     * 培训合同
     */
    private String trainingContract;

    /**
     * 其他材料
     */
    private String otherMaterial;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
