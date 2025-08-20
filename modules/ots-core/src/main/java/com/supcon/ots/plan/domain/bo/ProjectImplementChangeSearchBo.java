package com.supcon.ots.plan.domain.bo;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class ProjectImplementChangeSearchBo {

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目分类
     */
    private String projectType;

    /**
     * 项目LD
     */
    private String projectLeader;

    /**
     * 变更类型
     */
    private String changeType;
}
