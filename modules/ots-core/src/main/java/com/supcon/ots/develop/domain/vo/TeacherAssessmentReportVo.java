package com.supcon.ots.develop.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.develop.domain.TeacherAssessmentReport;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 讲师评估报告视图对象 ots_teacher_assessment_report
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Data
@AutoMapper(target = TeacherAssessmentReport.class)
public class TeacherAssessmentReportVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 讲师评估报告id
     */
    private Long teacherAssessmentReportId;

    /**
     * 项目评估报告id
     */
    private Long projectAssessmentReportId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 讲师id
     */
    private Long teacherId;

    /**
     * 讲师名
     */
    @Translation(mapper = "teacherId", type = TransConstant.USER_ID_TO_NICKNAME)
    private String teacherName;

    /**
     * 小结
     */
    private String summary;

    /**
     * 分析
     */
    private String analyse;

}
