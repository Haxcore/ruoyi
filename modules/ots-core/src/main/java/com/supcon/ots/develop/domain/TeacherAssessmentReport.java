package com.supcon.ots.develop.domain;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 讲师评估报告对象 ots_teacher_assessment_report
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_teacher_assessment_report")
public class TeacherAssessmentReport extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 讲师评估报告id
     */
    @TableId(value = "teacher_assessment_report_id")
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
     * 小结
     */
    private String summary;

    /**
     * 分析
     */
    private String analyse;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
