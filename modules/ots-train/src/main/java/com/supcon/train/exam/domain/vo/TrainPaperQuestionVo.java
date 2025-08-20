package com.supcon.train.exam.domain.vo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 试卷添加题目业务逻辑类
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TrainPaperQuestionVo extends BaseEntity {

    long paperId;

    List<Long> ids;

    float score;
}
