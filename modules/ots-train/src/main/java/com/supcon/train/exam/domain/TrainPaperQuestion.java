package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 试卷题目POJO
 */
@Data
@TableName(value = "ots_train_paper_questions")
public class TrainPaperQuestion {

    long paperId;

    long questionId;

    long questionOrder;

    float questionScore;
}
