package com.supcon.ots.develop.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.supcon.ots.develop.domain.Questions;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 问卷问题视图对象 ots_questions
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Questions.class)
public class QuestionsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问题id
     */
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

}
