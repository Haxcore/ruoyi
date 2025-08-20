package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 课程概述详情对象 ots_course_overview
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_course_overview")
public class CourseOverview extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "course_id")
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
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
