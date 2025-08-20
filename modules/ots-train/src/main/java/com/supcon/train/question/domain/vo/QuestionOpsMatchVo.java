package com.supcon.train.question.domain.vo;

import com.supcon.train.question.domain.QuestionOpsMatch;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 题目选项pojo
 */
@Data
@AutoMapper(target = QuestionOpsMatch.class)
public class QuestionOpsMatchVo {

    Long option_aid;

    Long option_bid;

    Long qid;
}
