package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseComment;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程任务评价对象 ots_train_course_task_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseComment.class, reverseConvertGenerate = false)
public class CourseTaskCommentBo extends BaseEntity {

    /**
     * 主键id
     */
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
