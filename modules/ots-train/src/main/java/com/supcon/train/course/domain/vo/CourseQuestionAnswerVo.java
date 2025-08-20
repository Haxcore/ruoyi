package com.supcon.train.course.domain.vo;

import com.supcon.train.course.domain.CourseQuestionAnswer;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程问答回答
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Data
@AutoMapper(target = CourseQuestionAnswer.class)
public class CourseQuestionAnswerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long answerId;

    /**
     * 课程问答id
     */
    private Long courseQuestionId;

    /**
     * 回答人id
     */
    private Long replyId;

    /**
     * 回答人用户名
     */
    private String replyNickName;

    /**
     * 回答人头像
     */
    private String replyAvatar;

    /**
     * 回答时间
     */
    private Date replyTime;

    /**
     * 回答内容
     */
    private String replyContent;
}
