package com.supcon.train.question.domain.bo;

import com.supcon.train.question.domain.QuestionOpsMatch;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 题目选项pojo
 */
@Data
@AutoMapper(target = QuestionOpsMatch.class)
public class QuestionOpsMatchBo {

    Long option_aid;

    Long option_bid;

    Long qid;
}
