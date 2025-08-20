package com.supcon.ots.develop.domain.vo;

import lombok.Data;

@Data
public class ProjectCoursesVo {

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 课程名
     */
    private String courseName;

    /**
     * 总批次
     */
    private Integer totalBatches;
}
