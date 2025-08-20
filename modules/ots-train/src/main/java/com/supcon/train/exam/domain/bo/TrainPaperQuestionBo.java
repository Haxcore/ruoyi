package com.supcon.train.exam.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.question.annotation.QuestionType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.List;

/**
 * 试卷添加题目业务逻辑类
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TrainPaperQuestionBo extends BaseEntity {

    long paperId;

    List<Long> ids;

    float score;

    QuestionType qtype;
}
