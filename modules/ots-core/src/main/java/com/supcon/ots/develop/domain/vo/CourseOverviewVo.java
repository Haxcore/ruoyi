package com.supcon.ots.develop.domain.vo;

import com.supcon.ots.develop.domain.CourseOverview;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 课程概述详情视图对象 ots_course_overview
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Data
@AutoMapper(target = CourseOverview.class)
public class CourseOverviewVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long courseId;

    /**
     * 项目大纲id
     */
    private Long projectOutlineId;

    /**
     * 培训课程名名
     */
    private String courseName;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 讲师
     */
    private String teachers;

    /**
     * 课时
     */
    private Integer classHour;

    /**
     * 讲师姓名
      */
    private String teacherNames;

}
