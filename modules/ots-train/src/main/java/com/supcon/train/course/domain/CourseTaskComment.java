package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;

/**
 * 课程任务评价对象 ots_train_course_task_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@TableName("ots_train_course_task_comment")
public class CourseTaskComment extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 课程评价id
     */
    private Long commentId;

    /**
     * 课程任务id
     */
    private Long taskId;

    /**
     * 人员id，评价人
     */
    private Long userId;

    /**
     * 删除标志位，0-未删除，2-已删除
     */
    @TableLogic
    private String delFlag;

    /**
     * 必要性评分
     */
    private Double necessityRate;

    /**
     * 针对性评分
     */
    private Double pertinenceRate;

    /**
     * 提高程度评分
     */
    private Double processRate;
}
