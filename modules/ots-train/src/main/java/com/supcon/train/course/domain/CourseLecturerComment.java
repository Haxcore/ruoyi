package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;

/**
 * 课程讲师评价对象 ots_train_course_lecturer_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@TableName("ots_train_course_lecturer_comment")
public class CourseLecturerComment extends BaseEntity {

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
     * 课程评价id
     */
    private Long commentId;

    /**
     * 讲师id
     */
    private Long lecturerId;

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
     * 专业知识水平
     */
    private Double knowledgeRate;

    /**
     * 教学态度
     */
    private Double attitudeRate;

    /**
     * 课程互动性
     */
    private Double interactionRate;

    /**
     * 教学形式灵活
     */
    private Double flexibleRate;

    /**
     * 讲解清楚
     */
    private Double explainRate;
}
