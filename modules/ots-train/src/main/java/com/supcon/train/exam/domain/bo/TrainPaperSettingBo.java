package com.supcon.train.exam.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainPaperSetting;
import com.supcon.train.question.annotation.QuestionType;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 试卷题目业务逻辑类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainPaperSetting.class)
public class TrainPaperSettingBo extends BaseEntity {

    private Long id;

    /**
     * 题目类型
     */
    private QuestionType questionType;

    /**
     * 题目设置数量
     */
    private int number;

    /**
     * 题目设置分数
     */
    private double score;

    /**
     * 是否自动生成分值
     */
    private boolean scoreAutoGenerate;

    private Long pid;

    private String professional;
}
