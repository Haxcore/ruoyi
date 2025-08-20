package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 项目基础信息对象 ots_project_basic_info
 *
 * @author 张卫东
 * @date 2024-05-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_basic_info")
public class ProjectBasicInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    @TableId(value = "project_id")
    private Long projectId;

    /**
     * 年度计划项目id
     */
    private Long ypProjectId;

    /**
     * 培训项目名称
     */
    private String projectName;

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
     * 年份
     */
    private String year;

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
     * 能力要求
     */
    private String requiredAbility;

    /**
     * 现有能力
     */
    private String existingAbility;

    /**
     * 能力差距
     */
    private String abilityGap;

    /**
     * 培训目标
     */
    private String trainingTarget;

    /**
     * 培训时间
     */
    private String trainingTime;

    /**
     * 授课地点
     */
    private String teachingLocation;

    /**
     * 项目审查状态
     */
    private String censorStatus;

    /**
     * 状态
     */
    private String status;

    /**
     * 创建类型
     */
    private String createType;

    /**
     * 表单Id
     */
    private Long formId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
