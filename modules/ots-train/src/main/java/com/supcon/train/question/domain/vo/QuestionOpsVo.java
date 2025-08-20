package com.supcon.train.question.domain.vo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.question.domain.QuestionOps;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 题目选项pojo
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = QuestionOps.class)
public class QuestionOpsVo extends BaseEntity {
    /**
     * 选项id
     */
    private Long opsId;

    /**
     * 题目ID
     */
    private Long qId;

    /**
     * 选项内容
     */
    private String opsContent;

    private boolean isRight;

    private String indexText;

    private Long optionCode;

    private int sortOrder;

    private Long code;

    private Long score;

}
