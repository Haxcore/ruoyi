package com.supcon.ots.develop.domain.vo;

import com.supcon.ots.develop.domain.ProjectAssessmentReport;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


/**
 * 项目评估报告视图对象 ots_project_assessment_report
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Data
@AutoMapper(target = ProjectAssessmentReport.class)
public class ProjectAssessmentReportVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目评估报告id
     */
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
     * 讲师评估报告
     */
    private List<TeacherAssessmentReportVo> teacherAssessmentReportVos;


}
