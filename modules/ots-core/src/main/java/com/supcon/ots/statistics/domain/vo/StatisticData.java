package com.supcon.ots.statistics.domain.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class StatisticData {

    /**
     * 培训项目总数
     */
    private Integer totalProjects;

    /**
     * 进行中的项目数
     */
    private Integer totalOngoingProjects;

    /**
     * 已结课的项目数
     */
    private Integer totalFinishedProjects;

    /**
     * 已培训人数
     */
    private Integer totalTrainedLearners;

    /**
     * 培训总课时
     */
    private BigDecimal totalTrainingHours;
}
