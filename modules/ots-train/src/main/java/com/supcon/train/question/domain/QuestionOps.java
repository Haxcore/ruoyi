package com.supcon.train.question.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 题目选项pojo
 */
@Data
@TableName(value = "ots_train_question_ops")
@EqualsAndHashCode(callSuper = true)
public class QuestionOps extends BaseEntity {
    /**
     * 选项id
     */
    @TableId(value = "ops_id")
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

    private String delFlag;

    private String indexText;

    private Long optionCode;

    private Long sortOrder;

    private Long score;

}
