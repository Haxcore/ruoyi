package com.supcon.ots.develop.domain;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 课程实施记录对象 ots_course_implement_record
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_course_implement_record")
public class CourseImplementRecord extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 课程实施记录id
     */
    @TableId(value = "implement_record_id")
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
     * 项目实施id
     */
    private Long projectImplementId;

    /**
     * 培训日期
     */
    private Date trainingDate;

    /**
     * 开始时间
     */
    private Date beginTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 授课地点
     */
    private String teachingLocation;

    /**
     * 讲师ids
     */
    private String teachers;

    /**
     * 课时
     */
    private Integer courseHour;

    /**
     * 总批次
     */
    private Integer totalBatches;

    /**
     * 实施批次
     */
    private Integer batches;

    /**
     * 每批人总课次
     */
    private Integer totalCourses;

    /**
     * 课次
     */
    private Integer courses;

    /**
     * 培训签到表
     */
    private String signInSheet;

    /**
     * 培训照片
     */
    private String trainingPhotos;

    /**
     * 课程实施状态
     */
    private String status;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
