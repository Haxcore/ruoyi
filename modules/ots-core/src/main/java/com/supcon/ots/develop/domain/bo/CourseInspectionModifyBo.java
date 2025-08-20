package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.CourseInspection;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 课程巡查业务对象 ots_course_inspection
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
@Data
@AutoMapper(target = CourseInspection.class, reverseConvertGenerate = false)
public class CourseInspectionModifyBo{

    /**
     * 课程巡查id
     */
    @NotNull(message = "课程巡查id不能为空")
    private Long courseInspectionId;

    /**
     * 巡查内容
     */
    @NotBlank(message = "巡查内容不能为空")
    private String inspectionContent;

}
