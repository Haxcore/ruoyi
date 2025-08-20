package com.supcon.train.exam.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainExamError;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考试异常业务对象
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainExamError.class,reverseConvertGenerate = false)
public class TrainExamErrorBo extends BaseEntity {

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
    Boolean errorRelease;

    String userName;
}
