package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;

/**
 * 课程任务记录 ots_train_course_task_answer
 *
 * @author lijiaxin
 * @date 2025-02-18
 */
@Data
@TableName("ots_train_course_task_answer")
public class CourseTaskAnswer extends BaseEntity {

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
     * 课程任务id
     */
    private Long taskId;

    /**
     * 用户id(创建者)
     */
    private Long userId;

    /**
     * 删除标志位，0-未删除，2-已删除
     */
    @TableLogic
    private String delFlag;

    /**
     * 任务类型，0-文档任务，1-视频任务，2-考试任务
     */
    private String taskType;

    /**
     * 进度
     */
    private Integer process;

    /**
     * 用时
     */
    private Integer useTime;

    /**
     * 考试报告id
     */
    private Long examReportId;
}
