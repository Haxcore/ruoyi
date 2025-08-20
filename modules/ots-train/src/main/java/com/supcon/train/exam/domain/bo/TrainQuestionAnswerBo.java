package com.supcon.train.exam.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainQuestionAnswer;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 题目答案类（保存题目-用户-答案的关联）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainQuestionAnswer.class)
public class TrainQuestionAnswerBo extends BaseEntity {

    private Long id;
    /**
     * 报告id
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

    private String answerText;

    private String questionText;

    private String type;

    private Double score;

    private String questionAnswer;

    private String comment;

    private Double originScore;

    private int rightState;
}
