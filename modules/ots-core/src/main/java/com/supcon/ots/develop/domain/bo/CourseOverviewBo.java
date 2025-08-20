package com.supcon.ots.develop.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.develop.domain.CourseOverview;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程概述详情业务对象 ots_course_overview
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseOverview.class, reverseConvertGenerate = false)
public class CourseOverviewBo extends BaseEntity {

    /**
     * 主键id
     */
    @NotNull(message = "主键id不能为空", groups = { EditGroup.class })
    private Long courseId;

    /**
     * 项目大纲id
     */
    @NotNull(message = "项目大纲id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectOutlineId;

    /**
     * 培训课程名名
     */
    @NotBlank(message = "培训课程名名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseName;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectId;

    /**
     * 培训项目名称
     */
    @NotBlank(message = "培训项目名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String projectName;

    /**
     * 讲师
     */
    @NotBlank(message = "讲师不能为空", groups = { AddGroup.class, EditGroup.class })
    private String teachers;

}
