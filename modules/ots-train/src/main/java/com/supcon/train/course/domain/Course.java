package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;
import java.util.Date;

/**
 * 课程对象 ots_train_course
 *
 * @author lijiaxin
 * @date 2025-02-10
 */
@Data
@TableName("ots_train_course")
public class Course extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 课程名称
     */
    private String name;

    /**
     * 删除标志位，0-未删除，2-已删除
     */
    @TableLogic
    private String delFlag;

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
}
