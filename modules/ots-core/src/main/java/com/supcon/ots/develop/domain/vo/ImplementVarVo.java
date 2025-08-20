package com.supcon.ots.develop.domain.vo;

import lombok.Data;

@Data
public class ImplementVarVo {

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 实施月份
     */
    private String implMonth;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 课程名
     */
    private String courseName;

    /**
     * 批次
     */
    private Integer batches;

}
