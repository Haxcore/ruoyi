package com.supcon.ots.plan.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.plan.domain.ProjectInfo;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目信息业务对象 ots_project_info
 *
 * @author 张卫东
 * @date 2024-04-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ProjectInfo.class, reverseConvertGenerate = false)
public class ProjectInfoEditBo extends BaseEntity {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;


    /**
     * 培训项目名称
     */
    @NotBlank(message = "培训项目名称不能为空")
    private String projectName;

    /**
     * 年度计划id
     */
    @NotNull(message = "年度计划id不能为空")
    private Long yearlyPlanId;

    /**
     * 项目编号
     */
    private String projectNo;

    /**
     * 分类 0实训 1理论培训
     */
    private String projectType;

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
     * 状态 0未分配 1已分配
     */
    private String status;

    /**
     * 讲师实施月份
     */
    private String planImplementMonth;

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


}
