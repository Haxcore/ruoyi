package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.ProjectInfoPlanImplVo;
import com.supcon.ots.plan.domain.vo.ProjectInfoVo;
import com.supcon.ots.plan.domain.vo.ProjectStatisticsInfoVo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * 项目信息Service接口
 *
 * @author 张卫东
 * @date 2024-04-07
 */
public interface IProjectInfoService {

    /**
     * 查询项目信息
     */
    ProjectInfoVo queryById(Long projectId);

    /**
     * 查询项目信息列表
     */
    TableDataInfo<ProjectInfoVo> queryPageList(ProjectInfoSearchBo bo, PageQuery pageQuery);

    /**
     * 查询项目信息列表
     */
    List<ProjectInfoVo> queryList(ProjectInfoSearchBo bo);

    /**
     * 新增项目信息
     */
    Boolean insertByBo(ProjectInfoAddBo bo);

    /**
     * 修改项目信息
     */
    Boolean updateByBo(ProjectInfoEditBo bo);

    /**
     * 校验并批量删除项目信息信息
     */
    Boolean deleteWithValidById(Long projectId);

    /**
     * 查询未分配的项目信息列表
     * @param yearlyPlanId
     * @param pageQuery
     * @return
     */
    TableDataInfo<ProjectInfoVo> queryUndistributedPageList(Long yearlyPlanId, PageQuery pageQuery);

    /**
     * 分配项目给LD
     * @param projectIds
     * @param leaderId
     * @return
     */
    Boolean distributionProject(Long[] projectIds, Long leaderId);

    /**
     * 确认分配
     * @param yearlyPlanId
     * @return
     */
    Boolean confirmDistribution(Long yearlyPlanId);

    /**
     * 项目LD提交项目
     * @param projectId
     * @return
     */
    Boolean leaderSubmit(Long formId, Long projectId);

    /**
     * 项目管理员驳回项目
     * @return
     */
    Boolean managerReject(RejectBo bo);

    /**
     * 管理员提交审批
     * @param yearlyPlanId
     * @return
     */
    Boolean managerSubmit(Long yearlyPlanId);

    /**
     * 审批员审批
     * @param bo type=1 审批通过 2 审批不通过
     * @return
     */
    Boolean approverApprove(ProjectApprovalBo bo);

    /**
     * 获取审批意见
     * @param yearlyPlanId
     * @return
     */
    ApprovalRecordVo getApprovalOpinion(Long yearlyPlanId);

    /**
     * 发布年度计划
     * @param yearlyPlanId
     * @return
     */
    Boolean publishYearlyPlan(Long yearlyPlanId);

    /**
     * 催办LD编写项目
     * @param projectInfoId
     * @return
     */
    Boolean urge(Long projectInfoId);

    void export(Long yearlyPlanId, HttpServletResponse response);

    /**
     * 获取年度计划实施数据
     * @param yearlyPlanId
     * @return
     */
    List<ProjectInfoPlanImplVo> getPlanImpl(Long yearlyPlanId);

    /**
     * 管理员修改项目名称或leader
     * @param bo
     * @return
     */
    Boolean updateByBo(ProjectInfoModifyBo bo);

    /**
     * 审批员提交审批结果
     * @param yearlyPlanId
     * @return
     */
    Boolean submitApprovalResult(Long yearlyPlanId);

    /**
     * 项目管理员过去项目统计信息
     * @param yearlyPlanId
     * @return
     */
    List<ProjectStatisticsInfoVo> getProjectStatisticsInfo(Long yearlyPlanId);
}
