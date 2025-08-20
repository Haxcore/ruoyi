package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 问卷问题对象 ots_questions
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_questions")
public class Questions extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问题id
     */
    @TableId(value = "question_id")
    private Long questionId;

    /**
     * 问卷ID
     */
    private Long questionnaireId;

    /**
     * 问题标题
     */
    private String title;

    /**
     * 标题序号
     */
    private Long titleSort;

    /**
     * 问题
     */
    private String question;

    /**
     * 问题序号
     */
    private Long questionSort;

    /**
     * 问题类型
     */
    private String questionType;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
