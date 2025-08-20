package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.plan.domain.ProjectInfo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 项目信息视图对象 ots_project_info
 *
 * @author
 * @date 2024-04-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectInfo.class)
public class ProjectInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 年度计划id
     */
    private Long yearlyPlanId;

    /**
     * 培训项目名称
     */
    @ExcelProperty(value = "培训项目名称")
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
     * 讲师姓名
     */
    private String teacherNames;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 项目LD姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String projectLeaderName;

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
     * 状态 0未分配 1已分配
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

}
