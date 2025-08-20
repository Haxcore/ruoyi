package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 项目重点说明对象 ots_project_focus
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_focus")
public class ProjectFocus extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目重点id
     */
    @TableId(value = "project_focus_id")
    private Long projectFocusId;

    /**
     * 项目大纲id
     */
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
     * 说明
     */
    @TableField("`explain`")
    private String explain;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
