package com.supcon.ots.develop.domain.vo;

import com.supcon.ots.develop.domain.CourseInspection;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 课程巡查视图对象 ots_course_inspection
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
@Data
@AutoMapper(target = CourseInspection.class)
public class CourseInspectionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 课程巡查id
     */
    private Long courseInspectionId;

    /**
     * 课程计划id
     */
    private Long projectImplementId;

    /**
     * 年份
     */
    private String year;

    /**
     * 星期
     */
    private String week;

    /**
     * 实施日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone="GMT+8")
    private Date implDate;

    /**
     * 项目名称
     */
    private String projectName;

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
     * 巡查内容
     */
    private String inspectionContent;

    /**
     * 巡查状态
     */
    private String inspectionStatus;

}
