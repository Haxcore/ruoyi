package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 试卷题目POJO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "ots_train_paper_setting")
public class TrainPaperSetting extends BaseEntity {

    private Long id;

    /**
     * 题目类型
     */
    private String questionType;

    /**
     * 题目设置数量
     */
    private int number;

    /**
     * 题目设置分数
     */
    private double score;

    private Long pid;

    private String professional;

}
