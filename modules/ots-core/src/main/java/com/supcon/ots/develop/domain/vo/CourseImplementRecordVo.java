package com.supcon.ots.develop.domain.vo;

import com.supcon.ots.develop.domain.CourseImplementRecord;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * 课程实施记录视图对象 ots_course_implement_record
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@AutoMapper(target = CourseImplementRecord.class)
public class CourseImplementRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 课程实施记录id
     */
    private Long implementRecordId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 课程概述id
     */
    private Long courseId;

    /**
     * 总批次
     */
    private Long totalBatches;

    /**
     * 实施批次
     */
    private Long batches;

    /**
     * 培训签到表
     */
    private String signInSheet;

    /**
     * 培训照片
     */
    private String trainingPhotos;

    /**
     * 授课时间
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone="GMT+8")
    private Date trainingDate;

    /**
     * 课程实施状态
     */
    private String status;

    /**
     * 讲师课时
     */
    private List<TeacherClassHourVo> teacherClassHours;

}
