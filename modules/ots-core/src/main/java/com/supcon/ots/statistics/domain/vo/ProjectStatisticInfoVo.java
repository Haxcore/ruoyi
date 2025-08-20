package com.supcon.ots.statistics.domain.vo;

import lombok.Data;

@Data
public class ProjectStatisticInfoVo {

    /**
     * 学员id
     */
    private Long id;

    /**
     * 学员姓名
     */
    private String name;

    /**
     * 工号
     */
    private String number;

    /**
     * 课程名称
     */
    private String courseName;

    /**
     * 批次
     */
    private Integer batch;

    /**
     * 讲师
     */
    private String teacher;

    /**
     * 培训成绩
     */
    private Double score;

    /**
     * 培训时间
     */
    private String date;

}
