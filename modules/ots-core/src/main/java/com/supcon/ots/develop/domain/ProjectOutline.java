package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 项目大纲对象 ots_project_outline
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_outline")
public class ProjectOutline extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目大纲id
     */
    @TableId(value = "project_outline_id")
    private Long projectOutlineId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 项目需求类型
     */
    private String projectDemandType;

    /**
     * 情况概述
     */
    private String situationOverview;

    /**
     * 补充事项说明
     */
    private String replenishItem;

    /**
     * 表单ID
     */
    private Long formId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
