package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseQuestionAnswer;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程问答回答对象 ots_train_course_question_answer
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseQuestionAnswer.class, reverseConvertGenerate = false)
public class CourseQuestionAnswerBo extends BaseEntity {

    /**
     * 主键id
     */
    private Long answerId;

    /**
     * 课程问答id
     */
    private Long courseQuestionId;

    /**
     * 用户id(创建者)
     */
    private Long userId;

    /**
     * 回答内容
     */
    private String content;
}
