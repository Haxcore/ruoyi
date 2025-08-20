package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.annotation.PaperType;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 试卷题目POJO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "ots_train_paper")
public class TrainPaper extends BaseEntity {

    @TableField(value = "id")
    private Long id;

    private String name;
    /**
     * 试卷类型
     */
    private PaperType type;

    private String description;

    private boolean hiddenName;

    private boolean autoGroup;
}
