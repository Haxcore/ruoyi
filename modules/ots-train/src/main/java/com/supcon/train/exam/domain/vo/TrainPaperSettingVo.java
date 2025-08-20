package com.supcon.train.exam.domain.vo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainPaperSetting;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 试卷设置视图类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainPaperSetting.class)
public class TrainPaperSettingVo extends BaseEntity {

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
    private float score;

    /**
     * 是否自动生成分值
     */
    private boolean scoreAutoGenerate;

    private Long pid;

    private String professional;

}
