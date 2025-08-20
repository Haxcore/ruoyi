package com.supcon.train.course.domain.vo;

import com.supcon.train.course.domain.Course;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程对象 ots_train_course
 *
 * @author lijiaxin
 * @date 2025-02-10
 */
@Data
@AutoMapper(target = Course.class)
public class CourseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long id;

    /**
     * 课程名称
     */
    private String name;

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 类别
     */
    private String type;

    /**
     * 状态
     */
    private String state;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 封面图片文件id
     */
    private String fileId;

    /**
     * 封面图片路径
     */
    private String filePath;

    /**
     * 学分
     */
    private Double score;

    /**
     * 简介
     */
    private String remark;

    /**
     * 目标
     */
    private String goal;

    /**
     * 课时分钟数
     */
    private Integer courseHour;

    /**
     * 讲师id
     */
    private String lecturerId;

    /**
     * 讲师名称
     */
    private String lecturerName;

    /**
     * 培训方式，0-线上，1-线下，2-线上线下
     */
    private String trainingType;

    /**
     * 指定批阅人
     */
    private Long reviewer;

    /**
     * 课程大纲
     */
    private String outline;

    /**
     * 完成状态
     */
    private String finish;

    /**
     * 学习进度
     */
    private String process;
}
