package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseQuestion;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程问答对象 ots_train_course_question
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseQuestion.class, reverseConvertGenerate = false)
public class CourseQuestionBo extends BaseEntity {

    /**
     * 主键id
     */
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
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 状态，是否关闭
     */
    private String state;
}
