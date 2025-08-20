package com.supcon.train.question.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.question.annotation.QuestionType;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 试卷题目POJO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "ots_train_question_base")
public class QuestionBase extends BaseEntity {

    @TableField(value = "id")
    private Long id;
    /**
     * 题目标题
     */
    @TableField(value = "question_title")
    private String questionTitle;

    /**
     * 题干
     */
    @TableField(value = "question_content")
    private String questionContent;

    /**
     * 题目类型
     */
    @TableField(value = "question_type")
    private QuestionType questionType;

    @TableField(value = "question_difficult")
    private String difficult;

    @TableField(value = "question_profile")
    private String profile;

    @TableField(value = "del_flag")
    private boolean delFlag;

    @TableField(value = "question_score")
    private float score;

    @TableField(value = "question_answer")
    private String answer;

    @TableField(value = "question_detail")
    private String detail;

    @TableField(value = "professional")
    private int professional;
}
