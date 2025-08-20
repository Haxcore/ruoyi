package com.supcon.ots.develop.domain.vo;

import com.supcon.ots.develop.domain.CourseImplementRecord;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 课程实施详情视图对象
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@AutoMapper(target = CourseImplementRecord.class)
public class CourseImplementRecordDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 课程实施详情id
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
     * 课程名称
     */
    private String courseName;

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
     * 实施批次
     */
    private Long batches;

    /**
     * 课次
     */
    private Long courses;

    /**
     * 实施记录状态
     */
    private String status;

}
