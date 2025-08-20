package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 项目信息对象 ots_project_info
 *
 * @author 张卫东
 * @date 2024-04-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_info")
public class ProjectInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    @TableId(value = "project_id")
    private Long projectId;

    /**
     * 年度计划id
     */
    private Long yearlyPlanId;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 项目编号
     */
    private String projectNo;

    /**
     * 分类 0实训 1理论培训
     */
    private String projectType;

    /**
     * 专业
     */
    private String subject;

    /**
     * 据点 0DCC 1DNCS 2分公司 3外部
     */
    private String place;

    /**
     * 项目内容
     */
    private String projectContent;

    /**
     * 培训对象
     */
    private String teachObject;

    /**
     * 讲师
     */
    private String teachers;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 标准学时
     */
    private Long standardClassHour;

    /**
     * 授课次数
     */
    private Long teachNumber;

    /**
     * 单节学时
     */
    private Long singleClassHour;

    /**
     * 是否新设课程 0否 1是
     */
    private String isNew;

    /**
     * 状态 0未分配 1已分配 2待完善 3管理员待审批 4已驳回 5待发布 6已发布 7审批员待审批
     */
    private String status;

    /**
     * 讲师计划实施月份
     */
    private String planImplementMonth;

    /**
     * 讲师实施月份
     */
    private String implementMonth;

    /**
     * 单次人数
     */
    private Long singlePersonNumber;

    /**
     * 每月批次
     */
    private Long monthlyBatches;

    /**
     * 累计批次
     */
    private Long totalBatches;

    /**
     * 累计人数
     */
    private Long totalPersonNumber;

    /**
     * 总课时
     */
    private Long totalClassHour;

    /**
     * 备注
     */
    private String remark;

    /**
     * 表单id
     */
    private Long formId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
