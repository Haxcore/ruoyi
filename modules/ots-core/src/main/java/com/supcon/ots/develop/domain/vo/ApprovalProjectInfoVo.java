package com.supcon.ots.develop.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


@Data
public class ApprovalProjectInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 项目大纲id
     */
    private Long projectOutlineId;

    /**
     * 项目LD姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String projectLeaderName;

    /**
     * 讲师
     */
    private String teachers;

    /**
     * 讲师姓名
     */
    private String teacherNames;

    /**
     * 审批人
     */
    private Long approver;

    /**
     * 审批人姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "approver")
    private String approverName;

    /**
     * 项目需求类型
     */
    private String projectDemandType;

    /**
     * 情况概述
     */
    private String situationOverview;


    /**
     * 课程概述
     */
    private List<CourseOverviewVo> courseOverviews;

    /**
     * 项目重点说明
     */
    private List<ProjectFocusVo> projectFocus;

    /**
     * 补充事项说明
     */
    private String replenishItem;

    /**
     * 项目改善清单
     */
    private List<ProjectImprovementListVo> projectImprovementList;

}
