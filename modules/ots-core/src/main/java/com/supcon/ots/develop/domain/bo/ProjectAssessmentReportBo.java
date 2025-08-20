package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.ProjectAssessmentReport;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 项目评估报告业务对象 ots_project_assessment_report
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Data
@AutoMapper(target = ProjectAssessmentReport.class, reverseConvertGenerate = false)
public class ProjectAssessmentReportBo {

    /**
     * 项目评估报告id
     */
//    @NotNull(message = "项目评估报告id不能为空")
    private Long projectAssessmentReportId;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 培训概述
     */
    @NotBlank(message = "培训概述不能为空")
    private String trainingOverview;

    /**
     * 课程小结
     */
    @NotBlank(message = "课程小结不能为空")
    private String courseSummary;

    /**
     * 课程分析
     */
    @NotBlank(message = "课程分析不能为空")
    private String courseAnalyse;

    /**
     * 课程内容小结
     */
    @NotBlank(message = "课程内容小结不能为空")
    private String managementSummary;

    /**
     * 课程内容分析
     */
    @NotBlank(message = "课程内容分析不能为空")
    private String managementAnalyse;

    /**
     * 学员建议
     */
    @NotBlank(message = "学员建议不能为空")
    private String learnerRecommendations;

    /**
     * 改进措施
     */
    @NotBlank(message = "改进措施不能为空")
    private String improveMeasures;

    /**
     * 改善事项
     */
    @NotBlank(message = "改善事项不能为空")
    private String improveItem;

    /**
     * 讲师评估报告
     */
    @Valid
    @NotEmpty(message = "讲师评估报告不能为空")
    private List<TeacherAssessmentReportBo> teacherAssessmentReports;

}
