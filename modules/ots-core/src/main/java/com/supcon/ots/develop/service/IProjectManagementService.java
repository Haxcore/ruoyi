package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.ProjectImplementQueryBo;
import com.supcon.ots.develop.domain.vo.*;

import java.util.List;

/**
 * 项目管理Service
 * @author 3362
 */
public interface IProjectManagementService {

    /**
     * 获取待审批项目列表
     *
     * @return
     */
    TableDataInfo<ApprovalProjectVo> queryPendingApprovalProjects(String projectName, String approvalType, PageQuery pageQuery);

    /**
     * 查询待审批项目详情
     * @param projectId 项目id
     * @return
     */
    ApprovalProjectInfoVo queryApprovalInfoByPjId(Long projectId);

    /**
     * 查询待实施项目列表
     *
     * @param projectName 项目名
     * @param subjects    专业
     * @param pageQuery   分页参数
     * @return
     */
    TableDataInfo<ImplementProjectVo> queryImplementProjects(String projectName, List<String> subjects, PageQuery pageQuery);

    /**
     * 查询项目实施详情
     * @param projectId 项目id
     * @param bo 项目实施查询bo
     * @return
     */
    ImplementProjectInfoVo queryImplementProjectInfo(Long projectId, ProjectImplementQueryBo bo);

    /**
     *
     * @param projectId 项目id
     * @return
     */
    List<ImplementVarVo> queryImplementVar(Long projectId);

    /**
     * 发布项目实施通知
     * @param projectImplementId 项目实施Id
     * @param courseId 课程概述Id
     * @return
     */
    boolean publishProjectImplementNotice(Long projectImplementId, Long courseId, Long projectId);

    TableDataInfo<ProjectScheduleInfo> getProjectSchedule(String projectName, String projectSchedule, PageQuery pageQuery);

    /**
     * 查询已实施的记录详情
     * @param implementRecordId 实施记录id
     * @return
     */
    ImplementProjectInfoVo queryImplementedProjectInfo(Long implementRecordId);
}
