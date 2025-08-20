package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;

/**
 * 课程问答回答对象 ots_train_course_question_answer
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Data
@TableName("ots_train_course_question_answer")
public class CourseQuestionAnswer extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "answer_id")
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
     * 删除标志位，0-未删除，2-已删除
     */
    @TableLogic
    private String delFlag;

    /**
     * 回答内容
     */
    private String content;
}
