package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 试卷题目POJO
 */
@Data
@TableName(value = "ots_train_exam_paper")
public class TrainPaperExam {

    @TableId(type = IdType.INPUT)
    long examId;

    long paperId;

    public TrainPaperExam(long eid, long pid) {
        examId=eid;
        paperId=pid;
    }
}
