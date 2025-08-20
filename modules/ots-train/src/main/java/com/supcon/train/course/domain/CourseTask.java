package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;
import java.util.Date;

/**
 * 课程任务 ots_train_course_task
 *
 * @author lijiaxin
 * @date 2025-02-12
 */
@Data
@TableName("ots_train_course_task")
public class CourseTask extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 任务名称
     */
    private String name;

    /**
     * 任务类型，0-文档任务，1-视频任务，2-考试任务
     */
    private String taskType;

    /**
     * 删除标志位，0-未删除，2-已删除
     */
    @TableLogic
    private String delFlag;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 文件类型后缀
     */
    private String fileSuffix;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 简介
     */
    private String remark;

    /**
     * 是否必做，0-否，1-是
     */
    private String mustDone;

    /**
     * 权重
     */
    private Double weight;

    /**
     * 最小学习时间
     */
    private int minViewTime;

    /**
     * 来源类型，1-本地，2-知识库
     */
    private String sourceType;

    /**
     * 培训要求
     */
    private String trainingRequirements;

    /**
     * 电子签名，0-否，1-是
     */
    private String needSign;

    /**
     * 是否在线验证，0-关闭，1-开启
     */
    private String checkOnlinePermission;

    /**
     * 在线验证次数
     */
    private int checkOnlineTime;

    /**
     * 考试id
     */
    private Long examId;

    /**
     * 是否允许切屏
     */
    private String limitPageChange;

    /**
     * 限制切屏次数
     */
    private int limitPageTime;

    /**
     * 是否允许粘贴
     */
    private String limitClipboard;
}
