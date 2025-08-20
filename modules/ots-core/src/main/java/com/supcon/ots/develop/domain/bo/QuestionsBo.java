package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.Questions;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 问卷问题业务对象 ots_questions
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Questions.class, reverseConvertGenerate = false)
public class QuestionsBo extends BaseEntity {

    /**
     * 问题id
     */
    @NotNull(message = "问题id不能为空", groups = { EditGroup.class })
    private Long questionId;

    /**
     * 问卷ID
     */
    @NotNull(message = "问卷ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long questionnaireId;

    /**
     * 问题标题
     */
    @NotBlank(message = "问题标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 标题序号
     */
    @NotNull(message = "标题序号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long titleSort;

    /**
     * 问题
     */
    @NotBlank(message = "问题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String question;

    /**
     * 问题序号
     */
    @NotNull(message = "问题序号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long questionSort;

    /**
     * 问题类型
     */
    @NotBlank(message = "问题类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String questionType;


}
