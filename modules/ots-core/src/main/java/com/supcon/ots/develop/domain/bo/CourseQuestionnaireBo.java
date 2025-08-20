package com.supcon.ots.develop.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.develop.domain.CourseQuestionnaire;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 课程问卷业务对象 ots_course_questionnaire
 *
 * @author ZhangWeiDong
 * @date 2024-09-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseQuestionnaire.class, reverseConvertGenerate = false)
public class CourseQuestionnaireBo extends BaseEntity {

    /**
     * 问卷id
     */
    @NotNull(message = "问卷id不能为空", groups = { EditGroup.class })
    private Long questionnaireId;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectId;

    /**
     * 问卷名
     */
    @NotNull(message = "问卷名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String questionnaireName;

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date beginTime;

    /**
     * 结束时间
     */
    @NotNull(message = "结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endTime;

    /**
     * 状态
     */
    @NotBlank(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;


}
