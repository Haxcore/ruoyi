package com.supcon.ots.develop.domain.bo;

import lombok.Data;

@Data
public class ProjectOutlineApprovalOpinions {

    /**
     * 需求形式审批意见
     */
    private String demandTypeOpinion;

    /**
     * 补充事项审批意见
     */
    private String replenishItemOpinion;

    /**
     * 课程概述审批意见
     */
    private String courseOverviewOpinion;

    /**
     * 项目重点说明审批意见
     */
    private String FocusOpinion;

    /**
     * 项目改善清单审批意见
     */
    private String improvementListOpinion;
}
