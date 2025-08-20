package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 题目答案类（保存题目-用户-答案的关联）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "ots_train_question_answer")
public class TrainQuestionAnswer extends BaseEntity {

    private Long id;
    /**
     * 考试id
     */
    private Long pid;
    /**
     * 成员id
     */
    private Long userId;
    /**
     * 题目id
     */
    private Long qid;

    private String type;
    /**
     * 考试答案静态保存，不随着题目变化
     */
    private String answerText;
    /**
     * 保存静态题目
     */
    private String questionText;

    private Double score;

    private String questionAnswer;

    @TableField(value="review_comment")
    private String comment;

    private Double originScore;

    private int rightState;
}
