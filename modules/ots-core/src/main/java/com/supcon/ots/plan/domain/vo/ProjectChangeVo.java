package com.supcon.ots.plan.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class ProjectChangeVo {

    /**
     * 项目实施变更id
     */
    private Long implementChangeId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 项目编号
     */
    private String projectNo;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 专业
     */
    private String subject;

    /**
     * 项目LD
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME)
    private Long projectLeader;

    /**
     * 授课对象
     */
    private String teachObject;

    /**
     * 项目分类
     */
    private String projectType;

    /**
     * 变更类型
     */
    private String changeType;

    /**
     * 变更原因
     */
    private String changeReason;

    /**
     * 变更人
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME)
    private Long changeBy;

    /**
     * 变更时间
     */
    private String changeDate;

    /**
     * 变更前
     */
    private String changeBefore;

    /**
     * 变更后
     */
    private String changeAfter;
}
