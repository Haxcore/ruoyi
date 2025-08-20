package com.supcon.ots.develop.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.develop.domain.CourseQuestionnaire;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * 课程问卷视图对象 ots_course_questionnaire
 *
 * @author ZhangWeiDong
 * @date 2024-09-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CourseQuestionnaire.class)
public class CourseQuestionnaireVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问卷id
     */
    private Long questionnaireId;

    /**
     * 问卷名
     */
    private String questionnaireName;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 课程Id
     */
    private Long courseId;

    /**
     * 课程名
     */
    private String courseName;

    /**
     * 讲师名
     */
    private List<TeacherInfoVo> teachers;

    /**
     * 开始时间
     */
    private Date beginTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     *qrCode
     */
    private Long qrCode;

    /**
     * qrCode  url
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL, mapper = "qrCode")
    private String qrCodeUrl;

    /**
     * 状态
     */
    private String status;

    /**
     * 问题列表
     */
    private List<QuestionsVo> questions;

}
