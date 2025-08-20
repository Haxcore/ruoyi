package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.TeacherAssessmentReport;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 讲师评估报告业务对象 ots_teacher_assessment_report
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Data
@AutoMapper(target = TeacherAssessmentReport.class, reverseConvertGenerate = false)
public class TeacherAssessmentReportBo {

    /**
     * 讲师评估报告id
     */
//    @NotNull(message = "讲师评估报告id不能为空")
    private Long teacherAssessmentReportId;

    /**
     * 项目评估报告id
     */
//    @NotNull(message = "项目评估报告id不能为空")
    private Long projectAssessmentReportId;

    /**
     * 讲师id
     */
    @NotNull(message = "讲师id不能为空")
    private Long teacherId;

    /**
     * 小结
     */
    @NotBlank(message = "小结不能为空")
    private String summary;

    /**
     * 分析
     */
    @NotBlank(message = "分析不能为空")
    private String analyse;


}
