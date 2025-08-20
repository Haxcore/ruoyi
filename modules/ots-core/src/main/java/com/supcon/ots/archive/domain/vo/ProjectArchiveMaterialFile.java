
package com.supcon.ots.archive.domain.vo;

import com.supcon.ots.archive.annotation.Comment;
import lombok.Data;

/**
 * 项目归档资料对象 ots_project_archive_material
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@Data
public class ProjectArchiveMaterialFile {

    /**
     * 培训需求及实施计划
     */
    @Comment("培训需求及实施计划")
    public String trainingDemand;

    /**
     * 项目变更说明
     */
    @Comment("项目变更说明")
    public String trainingProjectChange;

    /**
     * 项目实施通知
     */
    @Comment("项目实施通知")
    public String trainingImplementNotice;

    /**
     * 培训教材
     */
    @Comment("培训教材")
    public String trainingMaterial;

    /**
     * 培训签到表
     */
    @Comment("培训签到表")
    public String trainingSignInSheet;

    /**
     * 考核资料
     */
    @Comment("考核资料")
    public String assessmentMaterial;

    /**
     * 培训成绩单
     */
    @Comment("培训成绩单")
    public String trainingTranscripts;

    /**
     * 培讲师登记表
     */
    @Comment("培讲师登记表")
    public String trainingTeacherRecord;

    /**
     * 培训项目问卷
     */
    @Comment("培训项目问卷")
    public String trainingQuestionnaire;

    /**
     * 培训项目评估报告
     */
    @Comment("培训项目评估报告")
    public String assessmentReport;

    /**
     * 培训照片或录像
     */
    @Comment("培训照片或录像")
    public String trainingPhotos;

    /**
     * 培训项目大纲审核表
     */
    @Comment("培训项目大纲审核表")
    public String projectOutlineApproval;

    /**
     * 培训项目大纲改善表
     */
    @Comment("培训项目大纲改善表")
    public String projectOutlineImprove;

    /**
     * 培训课程大纲审核表
     */
    @Comment("培训课程大纲审核表")
    public String courseOutlineApproval;

    /**
     * 培训课程大纲改善表
     */
    @Comment("培训课程大纲改善表")
    public String courseOutlineImprove;

    /**
     * 培训项目清单
     */
    @Comment("培训项目清单")
    public String trainingProjectList;

    /**
     * 培训合同
     */
    @Comment("培训合同")
    public String trainingContract;

    /**
     * 其他材料
     */
    @Comment("其他材料")
    public String otherMaterial;

}
