package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.CourseImplementRecord;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 课程实施记录业务对象 ots_course_implement_record
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@AutoMapper(target = CourseImplementRecord.class, reverseConvertGenerate = false)
public class CourseImplementRecordBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 课程概述id
     */
    @NotNull(message = "课程概述id不能为空")
    private Long courseId;

    /**
     * 实施批次
     */
    @NotNull(message = "实施批次不能为空")
    private Long batches;

}
