package com.supcon.train.question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 题目选项pojo
 */
@Data
@TableName(value = "ots_train_question_ops_match")
public class QuestionOpsMatch{

    @TableId(type = IdType.INPUT)
    Long option_aid;

    Long option_bid;

    Long qid;
}
