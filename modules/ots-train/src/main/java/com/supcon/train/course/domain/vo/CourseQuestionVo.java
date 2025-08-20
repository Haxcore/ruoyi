package com.supcon.train.course.domain.vo;

import com.supcon.train.course.domain.CourseQuestion;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 课程问答
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Data
@AutoMapper(target = CourseQuestion.class)
public class CourseQuestionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
     * 课程任务名称
     */
    private String taskName;

    /**
     * 用户id(创建者)
     */
    private Long userId;

    /**
     * 提出人用户名
     */
    private String questionNickName;

    /**
     * 提出人头像
     */
    private String questionAvatar;

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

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

    /**
     * 问答回答集合
     */
    private List<CourseQuestionAnswerVo> answers;
}
