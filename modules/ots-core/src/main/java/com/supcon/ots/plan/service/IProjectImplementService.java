package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.ProjectImplementVo;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 项目实施Service接口
 *
 * @author 张卫东
 * @date 2024-04-24
 */
public interface IProjectImplementService {

    /**
     * 查询项目实施列表
     */
    TableDataInfo<Map<String, Object>> queryPageList(ProjectImplementSearchBo bo, PageQuery pageQuery, Boolean current);

    /**
     * 新增项目实施
     */
    Boolean insertByBo(ProjectImplementAddBo bo);

    /**
     * 新增变更项目实施
     */
    Boolean insertByBo(ProjectImplementChangeBo bo);


    Map<String, Object> queryInfoById(Long projectId, Date implDate);

    List<ProjectImplementVo> queryImplList(String implDate);

    /**
     * 管理员提交审批
     * @param monthlyPlanId 月度计划id
     * @return
     */
    Boolean managerSubmit(Long monthlyPlanId);

    /**
     * 审批员审批
     * @param bo
     * @return
     */
    Boolean approverApprove(MonthlyPlanApprovalBo bo);

    /**
     * 获取审批意见
     * @param monthlyPlanId
     * @return
     */
    ApprovalRecordVo getApprovalOpinion(Long monthlyPlanId);

    /**
     * 发布月度计划
     * @param monthlyPlanId
     * @return
     */
    Boolean publishMonthlyPlan(Long monthlyPlanId);

    /**
     * 获取项目变更信息
     * @param implDate
     * @return
     */
    List<Map<String, Object>> getChangeInfo(String implDate);

    /**
     * 获取项目实施变更信息
     * @param projectId 项目id
     * @return
     */
    Map<String, Map<String, Object>> getChangeInfoDetail(Long projectId, String implDate);

    /**
     * 删除项目实施信息
     * @param projectImplementIds
     * @return
     */
    Boolean deleteByIds(List<Long> projectImplementIds);

    /**
     * 获取当月每天课程数
     * @param implDate 月份 yyyy-MM-dd
     * @return
     */
    Map<Integer, Long> getCourseCount(String implDate);

    /**
     * 修改项目实施信息
     * @param bo
     * @return
     */
    Boolean updateByBo(ProjectImplementEditBo bo);

    /**
     * 查询项目实施
     * @param projectImplementId
     * @return
     */
    Map<String, Object> queryById(Long projectImplementId);

    /**
     * 取消项目变更
     * @param implementChangeId
     * @return
     */
    Boolean cancelProjectChange(Long implementChangeId);

    /**
     * 查询项目课程列表
     * @param projectId 项目id
     * @return
     */
    List<ProjectCoursesVo> getProjectCourseList(Long projectId);
}
