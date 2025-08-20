package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 试卷题目POJO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "ots_train_exam_error")
public class TrainExamError extends BaseEntity {

    long id;
    /**
     * 考试id
     */
    long examId;
    /**
     * 用户id
     */
    long userId;
    /**
     * 类型
     */
    int type;
    /**
     * 状态-是否恢复，默认为false
     */
    boolean errorRelease;

}
