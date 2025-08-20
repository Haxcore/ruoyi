package com.supcon.ots.develop.domain;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 项目评估报告对象 ots_project_assessment_report
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_assessment_report")
public class ProjectAssessmentReport extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目评估报告id
     */
    @TableId(value = "project_assessment_report_id")
    private Long projectAssessmentReportId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 培训概述
     */
    private String trainingOverview;

    /**
     * 课程小结
     */
    private String courseSummary;

    /**
     * 课程分析
     */
    private String courseAnalyse;

    /**
     * 课程内容小结
     */
    private String managementSummary;

    /**
     * 课程内容分析
     */
    private String managementAnalyse;

    /**
     * 学员建议
     */
    private String learnerRecommendations;

    /**
     * 改进措施
     */
    private String improveMeasures;

    /**
     * 改善事项
     */
    private String improveItem;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
