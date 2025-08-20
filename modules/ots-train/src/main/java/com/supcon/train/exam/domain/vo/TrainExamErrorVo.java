package com.supcon.train.exam.domain.vo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainExamError;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考试异常视图
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainExamError.class)
public class TrainExamErrorVo extends BaseEntity {

    long id;

    long examId;

    long userId;

    int type;

    boolean errorRelease;

    String userName;
}
