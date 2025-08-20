package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.Course;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 课程业务对象 ots_train_course
 *
 * @author lijiaxin
 * @date 2025-02-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Course.class, reverseConvertGenerate = false)
public class CourseBo extends BaseEntity {

    /**
     * id
     */
//    @NotNull(message = "主键id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 课程名称
     */
//    @NotBlank(message = "课程名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 类别
     */
//    @NotBlank(message = "课程类别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 状态
     */
//    @NotBlank(message = "课程状态不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 封面图片id
     */
    private String fileId;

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
}
