package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 考试讲师表
 */
@Data
@TableName("ots_train_teacher")
public class TrainTeacher {

    /**
     * 考试、课程id
     */
    private Long id;

    private Long teacherId;
}
