package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseLecturerComment;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程讲师评价对象 ots_train_course_lecturer_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseLecturerComment.class, reverseConvertGenerate = false)
public class CourseLecturerCommentBo extends BaseEntity {

    /**
     * 主键id
     */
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
