package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.DeptEntryVo;

import java.util.List;
import java.util.Map;

/**
 * 部门报名表Service接口
 *
 * @author 张卫东
 * @date 2024-05-16
 */
public interface IDeptEntryService {

    /**
     * 查询部门报名表
     */
    Map<String, Object> queryById(Long entryId);

    /**
     * 查询部门报名表列表
     */
    TableDataInfo<DeptEntryVo> queryPageList(DeptEntrySearchBo bo, PageQuery pageQuery);

    /**
     * 添加报名人员
     * @param
     * @return
     */
    Boolean addEntryUsers(DeptEntryAddBo bo);

    /**
     * 教培人员获取项目报名列表
     * @param bo
     * @return
     */
    TableDataInfo<Map<String, Object>> edccGetEntryList(String month, DeptEntrySearchBo bo, PageQuery pageQuery);

    /**
     * 删除部门报名人员
     * @param entryId
     * @param userId
     * @return
     */
    Boolean deleteDeptEntryUser(Long entryId, Long userId);

    /**
     * 教培人员获取项目报名详情
     * @param projectImplId
     * @return
     */
    List<Map<String, Object>> edccGetApprovalDetail(Long projectImplId);

    /**
     * 部门负责人提交报名信息
     * @param entryIds
     * @return
     */
    Boolean submitEntryInfo(List<Long> entryIds);

    /**
     * 审批员审批报名信息
     * @param bo
     * @return
     */
    Boolean approvalEntry(DeptEntryApprovalBo bo);

    /**
     * 部门负责人催促报名信息
     * @param deptId
     * @return
     */
    Boolean urge(Long entryId, Long deptId);

    /**
     * 发布项目报名表
     * @param monthlyEntryId
     * @return
     */
    Boolean publishEntry(Long monthlyEntryId);

    /**
     * 获取审批意见
     * @param entryId
     * @return
     */
    ApprovalRecordVo getApprovalOpinion(Long entryId);

    Boolean replaceEntryUser(EntryUserReplaceBo bo);

    Boolean addEntryUser(EntryUserAddBo bo);
}
