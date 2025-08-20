package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.CourseQuestionnaire;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;


/**
 * 问卷新增BO对象
 *
 * @author 张卫东
 * @date 2024-09-15
 */
@Data
@AutoMapper(target = CourseQuestionnaire.class, reverseConvertGenerate = false)
public class CourseQuestionnaireEditBo {

    /**
     * 问卷id
     */
    @NotNull(message = "问卷Id不能为空")
    private Long questionnaireId;

    /**
     * 项目id
     */
    @NotNull(message = "项目id")
    private Long projectId;

    /**
     * 课程id
     */
    @NotNull(message = "课程Id不能为空")
    private Long courseId;

    /**
     * 问卷名
     */
    @NotBlank(message = "问卷名不能为空")
    private String questionnaireName;

    /**
     * 讲师ids
     */
    @NotBlank(message = "讲师ids不能为空")
    private String teacherIds;

    /**
     * 问卷问题
     */
    @Valid
    @NotEmpty(message = "问卷问题不能为空")
    private List<QuestionsEditBo> questionsEditBos;

}
