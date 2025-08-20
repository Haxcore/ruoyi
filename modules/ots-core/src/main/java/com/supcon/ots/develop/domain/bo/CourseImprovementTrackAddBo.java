package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.CourseImprovementTrack;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 课程改进跟踪业务对象 ots_course_improvement_track
 *
 * @author ZhangWeiDong
 * @date 2024-10-12
 */
@Data
@AutoMapper(target = CourseImprovementTrack.class, reverseConvertGenerate = false)
public class CourseImprovementTrackAddBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id")
    private Long projectId;

    /**
     * 课程概述id
     */
    @NotNull(message = "课程概述id不能为空")
    private Long courseId;

    /**
     * 授课内容
     */
    @NotBlank(message = "授课内容不能为空")
    private String teachContent;

    /**
     * 教学方式
     */
    @NotBlank(message = "教学方式不能为空")
    private String teachMethod;

    /**
     * 变更内容
     */
    @NotBlank(message = "变更内容不能为空")
    private String changeContent;

    /**
     * 变更原因
     */
    @NotBlank(message = "变更原因不能为空")
    private String changeReason;

    /**
     * 变更详情
     */
    @NotBlank(message = "变更详情不能为空")
    private String changeDetail;

    /**
     * 实施情况
     */
    @NotBlank(message = "实施情况不能为空")
    private String implementationSituation;

    /**
     * 备注
     */
    private String remark;


}
