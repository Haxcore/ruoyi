package com.supcon.ots.plan.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.supcon.common.core.domain.dto.RoleDTO;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.plan.domain.ApprovalInfo;
import com.supcon.ots.plan.domain.ApprovalNodeConfig;
import com.supcon.ots.plan.domain.ApprovalRecord;
import com.supcon.ots.plan.constants.ApproverType;
import com.supcon.ots.plan.mapper.ApprovalInfoMapper;
import com.supcon.ots.plan.mapper.ApprovalNodeConfigMapper;
import com.supcon.ots.plan.mapper.ApprovalRecordMapper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.Bag;
import org.apache.commons.collections4.bag.HashBag;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApprovalService {

    private final ApprovalInfoMapper approvalInfoMapper;

    private final ApprovalNodeConfigMapper approvalNodeConfigMapper;

    private final ApprovalRecordMapper approvalRecordMapper;

    /**
     * 发起审批
     * @param formId 表单ID
     * @param objectId 业务表主键
     */
    public ApprovalInfo initiateApproval(Long formId, Long objectId) {
        ApprovalInfo approvalInfo = new ApprovalInfo();
        ApprovalNodeConfig approvalNodeConfig = approvalNodeConfigMapper.selectOne(
            Wrappers.<ApprovalNodeConfig>lambdaQuery()
                .select(ApprovalNodeConfig::getGroupId)
                .eq(ApprovalNodeConfig::getFormId, formId)
                .last("limit 1")
        );
        approvalInfo.setApprovalConfigGroupId(approvalNodeConfig.getGroupId());
        approvalInfo.setFormId(formId);
        approvalInfo.setInitiator(LoginHelper.getUserId());
        approvalInfo.setInitiatorTime(new Date());
        approvalInfo.setObjectId(objectId);
        approvalInfo.setCurrentNode(0);
        approvalInfo.setRecordNodeHistory("0");
        approvalInfoMapper.insert(approvalInfo);
        return approvalInfo;
    }

    /**
     * 发起审批
     * @param formId 表单ID
     * @param objectIds 业务表主键
     */
    public List<ApprovalInfo> initiateApproval(Long formId, List<Long> objectIds) {
        ApprovalNodeConfig approvalNodeConfig = approvalNodeConfigMapper.selectOne(
            Wrappers.<ApprovalNodeConfig>lambdaQuery()
                .select(ApprovalNodeConfig::getGroupId)
                .eq(ApprovalNodeConfig::getFormId, formId)
                .last("limit 1")
        );

        List<ApprovalInfo> approvalInfos = objectIds.stream().map(objectId -> {
            ApprovalInfo approvalInfo = new ApprovalInfo();
            approvalInfo.setApprovalConfigGroupId(approvalNodeConfig.getGroupId());
            approvalInfo.setFormId(formId);
            approvalInfo.setInitiator(LoginHelper.getUserId());
            approvalInfo.setInitiatorTime(new Date());
            approvalInfo.setObjectId(objectId);
            approvalInfo.setCurrentNode(0);
            approvalInfo.setRecordNodeHistory("0");
            return approvalInfo;
        }).toList();
        approvalInfoMapper.insertBatch(approvalInfos);
        return approvalInfos;
    }

    /**
     * 审批
     * @param formId 表单ID
     * @param objectId 业务表主键
     * @param approvalType 审批类型 1同意 2拒绝
     * @param approvalOpinion 审批意见
     */
    public void approval(Long formId, Long objectId, int approvalType, String approvalOpinion) {

        // 找到当前数据待审批节点
        ApprovalInfo info = approvalInfoMapper.selectOne(
            Wrappers.<ApprovalInfo>lambdaQuery()
                .select(ApprovalInfo::getApprovalInfoId, ApprovalInfo::getCurrentNode, ApprovalInfo::getRecordNodeHistory, ApprovalInfo::getEndState, ApprovalInfo::getApprovalConfigGroupId)
                .eq(ApprovalInfo::getFormId, formId)
                .eq(ApprovalInfo::getObjectId, objectId)
        );
        if (info == null) {
            throw new BaseException("审批流程不存在");
        };

        if ("1".equals(info.getEndState())) {
            throw new BaseException("审批流程已结束");
        }

        Integer currentNode = info.getCurrentNode();// 当前节点

        // 获取每个节点的审批设置
        Map<Integer, ApprovalNodeConfig> configMap  = approvalNodeConfigMapper.selectList(
            Wrappers.<ApprovalNodeConfig>lambdaQuery()
                .eq(ApprovalNodeConfig::getFormId, formId)
                .eq(ApprovalNodeConfig::getGroupId, info.getApprovalConfigGroupId())
        ).stream().collect(Collectors.toMap(ApprovalNodeConfig::getApprovalNode, ApprovalConfig -> ApprovalConfig));

        ApprovalNodeConfig currentNodeConfig = configMap.get(currentNode);
        String approverType = currentNodeConfig.getCurrentNodeApproverType();
        Long currentNodeApprover = currentNodeConfig.getCurrentNodeApprover();
        if (!LoginHelper.isSuperAdmin()) {
            if (ApproverType.PERSONNEL.getValue().equals(approverType) && !Objects.equals(currentNodeApprover, LoginHelper.getUserId())) {
                throw new BaseException("当前节点审批人不正确");
            } else if (ApproverType.ROLE.getValue().equals(approverType) && !LoginHelper.getLoginUser().getRoles().stream().map(RoleDTO::getRoleId).toList().contains(currentNodeApprover)) {
                throw new BaseException("当前节点审批人不正确");
            }
        }

        //查询此节点是否审批过
        List<String> historyNode = Arrays.stream(info.getRecordNodeHistory().split(",")).collect(Collectors.toList());
        Bag<String> bag = new HashBag<>(historyNode);
        //当前节点第几次审批
        int count = bag.getCount(currentNode.toString());

        if (approvalType == 1) { //同意
            approvalAgreeing(currentNode, info, configMap, formId, approvalOpinion, new Date(), count);
        } else if (approvalType == 2){//拒绝
            approvalRefuse(currentNode, info, configMap, formId, approvalOpinion, new Date(), count);
        } else if (approvalType == 3) { //Batting打回
            approvalBatting(currentNode, info, configMap, formId, approvalOpinion, new Date(), count);
        }
    }

    private void approvalBatting(Integer currentNode, ApprovalInfo info, Map<Integer, ApprovalNodeConfig> configMap, Long formId, String approvalOpinions, Date datetime, int count) {
        // 生成审批记录
        ApprovalRecord record = new ApprovalRecord();
        record.setApprovalInfoId(info.getApprovalInfoId());
        record.setFormId(formId);
        record.setApprovalUserId(LoginHelper.getUserId());
        record.setApprovalTime(datetime);
        record.setApprovalOpinions(approvalOpinions);
        record.setApprovalResult("3");
        record.setApprovalNode(currentNode);
        record.setApprovalCount(count);
        approvalRecordMapper.insert(record);

        // 回滚到初始节点
        info.setCurrentNode(0);
        info.setRecordNodeHistory(info.getRecordNodeHistory() + "," + info.getCurrentNode());
        approvalInfoMapper.updateById(info);
    }


    private void approvalRefuse(Integer currentNode, ApprovalInfo info, Map<Integer, ApprovalNodeConfig> configMap, Long formId, String approvalOptions, Date datetime, int count) {
        // 生成审批记录
        ApprovalRecord record = new ApprovalRecord();
        record.setApprovalInfoId(info.getApprovalInfoId());
        record.setFormId(formId);
        record.setApprovalUserId(LoginHelper.getUserId());
        record.setApprovalTime(datetime);
        record.setApprovalOpinions(approvalOptions);
        record.setApprovalResult("2");
        record.setApprovalNode(currentNode);
        record.setApprovalCount(count);
        approvalRecordMapper.insert(record);

        // 回滚上一个节点
        info.setCurrentNode(currentNode - 1);
        info.setRecordNodeHistory(info.getRecordNodeHistory() + "," + info.getCurrentNode());
        approvalInfoMapper.updateById(info);

    }

    private void approvalAgreeing(Integer currentNode, ApprovalInfo info, Map<Integer, ApprovalNodeConfig> configMap, Long formId, String approvalOptions, Date datetime, int count) {

        // 生成审批记录
        ApprovalRecord record = new ApprovalRecord();
        record.setApprovalInfoId(info.getApprovalInfoId());
        record.setFormId(formId);
        record.setApprovalUserId(LoginHelper.getUserId());
        record.setApprovalTime(datetime);
        record.setApprovalOpinions(approvalOptions);
        record.setApprovalResult("1");
        record.setApprovalNode(currentNode);
        record.setApprovalCount(count);
        approvalRecordMapper.insert(record);

        // 更新流程信息
        int nextNode = currentNode + 1;
        info.setCurrentNode(nextNode);
        info.setRecordNodeHistory(info.getRecordNodeHistory() + "," + info.getCurrentNode());
        //  判断下一个节点是不是最后一个节点,如果是可以结束节点了,不是则继续往下递归
        if ((configMap.keySet().size()) == nextNode) {
            info.setEndTime(datetime);
            info.setEndState("1");
        }
        approvalInfoMapper.updateById(info);
    }

}
