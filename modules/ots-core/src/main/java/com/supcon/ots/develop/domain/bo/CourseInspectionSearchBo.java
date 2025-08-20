package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.CourseInspection;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.Date;

/**
 * 课程巡查业务对象 ots_course_inspection
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
@Data
@AutoMapper(target = CourseInspection.class, reverseConvertGenerate = false)
public class CourseInspectionSearchBo {

    /**
     * 开始实施时间
     */
    private Date beginImplDate;

    /**
     * 结束实施时间
     */
    private Date endImplDate;

    /**
     * 巡查状态
     */
    private String inspectionStatus;

}
