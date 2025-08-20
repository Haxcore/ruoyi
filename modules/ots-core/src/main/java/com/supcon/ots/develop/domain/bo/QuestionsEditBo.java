package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.Questions;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 问卷问题业务对象 ots_questions
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
@Data
@AutoMapper(target = Questions.class, reverseConvertGenerate = false)
public class QuestionsEditBo {

    /**
     * 问题标题
     */
    @NotBlank(message = "问题标题不能为空")
    private String title;

    /**
     * 标题序号
     */
    @NotNull(message = "标题序号不能为空")
    private Long titleSort;

    /**
     * 问题
     */
    @NotBlank(message = "问题不能为空")
    private String question;

    /**
     * 问题序号
     */
    @NotNull(message = "问题序号不能为空")
    private Long questionSort;

    /**
     * 问题类型
     */
    @NotBlank(message = "问题类型不能为空")
    private String questionType;

}
