package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 项目改善清单对象 ots_project_improvement_list
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_improvement_list")
public class ProjectImprovementList extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目改善清单id
     */
    @TableId(value = "project_improvement_id")
    private Long projectImprovementId;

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
     * 改善内容
     */
    private String improvementContent;

    /**
     * 提交人
     */
    private String submitter;

    /**
     * 完成情况
     */
    private String completionSituation;

    /**
     * LD签名
     */
    private String ldSignature;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
