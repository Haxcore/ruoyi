package com.supcon.ots.develop.service;

import com.supcon.ots.develop.domain.bo.ProjectOutlineApprovalBo;
import com.supcon.ots.develop.domain.bo.ProjectOutlineBo;
import com.supcon.ots.develop.domain.vo.ProjectOutlineVo;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;

/**
 * 项目大纲Service接口
 *
 * @author 张卫东
 * @date 2024-06-11
 */
public interface IProjectOutlineService {

    /**
     * 查询项目大纲
     */
    ProjectOutlineVo queryById(Long projectId);

    /**
     * 修改项目大纲
     */
    Boolean updateByBo(ProjectOutlineBo bo);

    /**
     * 项目大纲参照功能
     * @param sourceProjectId
     * @param destProjectId
     * @return
     */
    Boolean refer(Long sourceProjectId, Long destProjectId);

    /**
     * 提交审批
     * @param projectOutlineId
     * @return
     */
    Boolean submitOutline(Long projectOutlineId);

    /**
     * 管理员提交审批
     * @param bo
     * @return
     */
    Boolean approvalOutline(ProjectOutlineApprovalBo bo);

    /**
     * 获取审批记录信息
     * @param projectOutlineId
     * @return
     */
    ApprovalRecordVo getApprovalInfo(Long projectOutlineId);
}
