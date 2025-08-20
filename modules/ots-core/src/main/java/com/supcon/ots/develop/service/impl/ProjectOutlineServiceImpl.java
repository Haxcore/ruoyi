package com.supcon.ots.develop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.json.utils.JsonUtils;
import com.supcon.common.sse.utils.SseMessageUtils;
import com.supcon.ots.develop.constants.DemandType;
import com.supcon.ots.develop.constants.ProjectBasicInfoStatus;
import com.supcon.ots.develop.domain.*;
import com.supcon.ots.develop.domain.bo.ProjectOutlineApprovalBo;
import com.supcon.ots.develop.domain.bo.ProjectOutlineBo;
import com.supcon.ots.develop.domain.vo.ProjectOutlineVo;
import com.supcon.ots.develop.mapper.*;
import com.supcon.ots.develop.service.IProjectOutlineService;
import com.supcon.ots.plan.domain.ApprovalInfo;
import com.supcon.ots.plan.domain.ApprovalRecord;
import com.supcon.ots.plan.domain.Message;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.MessageVo;
import com.supcon.ots.plan.constants.ApprovalType;
import com.supcon.ots.plan.mapper.ApprovalInfoMapper;
import com.supcon.ots.plan.mapper.ApprovalRecordMapper;
import com.supcon.ots.plan.mapper.MessageMapper;
import com.supcon.ots.plan.service.impl.ApprovalService;
import com.supcon.system.domain.SysUser;
import com.supcon.system.domain.vo.SysUserVo;
import com.supcon.system.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * 项目大纲Service业务层处理
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@RequiredArgsConstructor
@Service
public class ProjectOutlineServiceImpl implements IProjectOutlineService {

    private final ProjectOutlineMapper baseMapper;

    private final CourseOverviewMapper courseOverviewMapper;

    private final ProjectFocusMapper projectFocusMapper;

    private final ApprovalService approvalService;

    private final ApprovalInfoMapper approvalInfoMapper;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    private final SysUserMapper sysUserMapper;

    private final MessageMapper messageMapper;

    private final ApprovalRecordMapper approvalRecordMapper;

    private final ProjectImprovementListMapper improvementListMapper;


    /**
     * 查询项目大纲
     */
    @Override
    public ProjectOutlineVo queryById(Long projectId){
        LambdaQueryWrapper<ProjectOutline> lqw = Wrappers.<ProjectOutline>lambdaQuery().eq(ProjectOutline::getProjectId, projectId);
        return baseMapper.selectVoOne(lqw);
    }


    /**
     * 修改项目大纲
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(ProjectOutlineBo bo) {

        //修改项目状态为开发中
        Long projectId = bo.getProjectId();
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectId);
        if (ProjectBasicInfoStatus.TO_BE_DEVELOPED.equals(projectBasicInfo.getStatus())) {
            projectBasicInfoMapper.update(null, Wrappers.<ProjectBasicInfo>lambdaUpdate()
                .eq(ProjectBasicInfo::getProjectId, projectId)
                .eq(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.TO_BE_DEVELOPED)
                .set(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.OUTLINE_DEVELOPING)
            );
        }

        //删除改善清单
        String projectDemandType = bo.getProjectDemandType();
        if (!DemandType.COURSE_IMPROVE.equals(projectDemandType)) {
            improvementListMapper.delete(
                Wrappers.<ProjectImprovementList>lambdaUpdate()
                    .eq(ProjectImprovementList::getProjectOutlineId, bo.getProjectOutlineId())
            );
        }
        ProjectOutline update = MapstructUtils.convert(bo, ProjectOutline.class);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 项目大纲参照功能（复制项目大纲）
     *
     * @param sourceProjectId
     * @param destProjectId
     * @return
     */
    @Override
    public Boolean refer(Long sourceProjectId, Long destProjectId) {

        ProjectOutline destProjectOutline = baseMapper.selectOne(
            Wrappers.<ProjectOutline>lambdaQuery()
                .eq(ProjectOutline::getProjectId, sourceProjectId)
        );

        List<CourseOverview> courseOverviews = courseOverviewMapper.selectList(
            Wrappers.<CourseOverview>lambdaQuery()
                .eq(CourseOverview::getProjectId, sourceProjectId)
        );

        courseOverviews.forEach(courseOverview -> {
            courseOverview.setProjectId(destProjectId);
            courseOverview.setProjectOutlineId(destProjectOutline.getProjectOutlineId());
            courseOverview.setCourseId(null);
        });


        List<ProjectFocus> projectFoci = projectFocusMapper.selectList(
            Wrappers.<ProjectFocus>lambdaQuery()
                .eq(ProjectFocus::getProjectId, sourceProjectId)
        );

        projectFoci.forEach(projectFocus -> {
            projectFocus.setProjectId(destProjectId);
            projectFocus.setProjectOutlineId(destProjectOutline.getProjectOutlineId());
            projectFocus.setProjectFocusId(null);
        });

        return projectFocusMapper.insertBatch(projectFoci) && courseOverviewMapper.insertBatch(courseOverviews);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean submitOutline(Long projectOutlineId) {

        //校验项目大纲数据
        ProjectOutline projectOutline = baseMapper.selectById(projectOutlineId);
        if (Objects.isNull(projectOutline)) {
            throw new BaseException("项目大纲不存在");
        }
        if (StringUtils.isBlank(projectOutline.getProjectDemandType())) {
            throw new BaseException("请完善项目大纲需求方式");
        }
        if (StringUtils.isBlank(projectOutline.getSituationOverview())) {
            throw new BaseException("请完善项目大纲情况概述");
        }

        //校验课程概述数量
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectOutline.getProjectId());
        Long teachNumber = projectBasicInfo.getTeachNumber();

        Long count = courseOverviewMapper.selectCount(Wrappers.<CourseOverview>lambdaQuery().eq(CourseOverview::getProjectOutlineId, projectOutlineId));
        if (!Objects.equals(count, teachNumber)) {
            throw new BaseException("课程数量与授课次数不一致");
        }

        //校验项目状态
        String status = projectBasicInfo.getStatus();
        if (!ProjectBasicInfoStatus.OUTLINE_DEVELOPING.equals(status) && !ProjectBasicInfoStatus.OUTLINE_TO_BE_MODIFY.equals(status)) {
            throw new BaseException("项目状态有误，无法提交");
        }

        //校验项目审批节点
        ApprovalInfo approvalInfo = approvalInfoMapper.selectOne(
            Wrappers.<ApprovalInfo>lambdaQuery()
                .eq(ApprovalInfo::getFormId, projectOutline.getFormId())
                .eq(ApprovalInfo::getObjectId, projectOutlineId)
        );

        if (!approvalInfo.getCurrentNode().equals(0)) {
            throw new BaseException("项目大纲已提交，请勿重复提交");
        }

        //审批
        approvalService.approval(projectOutline.getFormId(), projectOutlineId, ApprovalType.AGREE.getValue(), null);

        //修改项目基础信息状态
        int updated = projectBasicInfoMapper.update(null,
            Wrappers.<ProjectBasicInfo>lambdaUpdate()
                .set(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.OUTLINE_TO_BE_APPROVAL)
                .eq(ProjectBasicInfo::getProjectId, projectOutline.getProjectId())
        );

        // 发送消息给审批员提醒审批
        List<SysUserVo> approves = sysUserMapper.selectUserByRoleIds(Wrappers.<SysUser>query().eq("r.role_id", 1801136866655653889L));

        List<Message> messages = approves.stream().map(approve -> {
            Message message = new Message();
            message.setReceptionUserId(approve.getUserId());
            message.setMessageName("项目大纲审批通知");
            message.setMessageContent("项目：" + projectOutline.getProjectName() + "，请您及时审批");
            return message;
        }).toList();

        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return updated > 0 && inserted;
    }

    /**
     * 管理员提交审批
     *
     * @param bo
     * @return
     */
    @Override
    public Boolean approvalOutline(ProjectOutlineApprovalBo bo) {
        Integer approvalType = bo.getApprovalType();
        if (approvalType.equals(ApprovalType.REFUSE.getValue()) && Objects.isNull(bo.getApprovalOpinions())) {
            throw new BaseException("请填写审批意见");
        }

        ProjectOutline projectOutline = baseMapper.selectById(bo.getProjectOutlineId());
        if (Objects.isNull(projectOutline)) {
            throw new BaseException("月度计划不存在");
        }

        Long projectId = projectOutline.getProjectId();

        //校验项目审批节点
        ApprovalInfo approvalInfo = approvalInfoMapper.selectOne(
            Wrappers.<ApprovalInfo>lambdaQuery()
                .eq(ApprovalInfo::getFormId, projectOutline.getFormId())
                .eq(ApprovalInfo::getObjectId, bo.getProjectOutlineId())
        );
        if (!approvalInfo.getCurrentNode().equals(1)) {
            throw new BaseException("审批节点有误，无法提交审批");
        }

        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectId);
        if (!ProjectBasicInfoStatus.OUTLINE_TO_BE_APPROVAL.equals(projectBasicInfo.getStatus())) {
            throw new BaseException("项目状态有误，无法提交审批");
        }

        approvalService.approval(projectOutline.getFormId(), bo.getProjectOutlineId(), approvalType, JsonUtils.toJsonString(bo.getApprovalOpinions()));
        if (approvalType.equals(ApprovalType.AGREE.getValue())) {
           projectBasicInfoMapper.update(null,
               Wrappers.<ProjectBasicInfo>lambdaUpdate()
                   .set(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.COURSE_OUTLINE_TO_BE_DEVELOPED)
                   .eq(ProjectBasicInfo::getProjectId, projectId)
           );
        } else if (approvalType.equals(ApprovalType.REFUSE.getValue())) {
            projectBasicInfoMapper.update(null,
                Wrappers.<ProjectBasicInfo>lambdaUpdate()
                    .set(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.OUTLINE_TO_BE_MODIFY)
                    .eq(ProjectBasicInfo::getProjectId, projectId)
            );
            // 发送消息给管理员提醒修改
            List<SysUserVo> approves = sysUserMapper.selectUserByRoleIds(Wrappers.<SysUser>query().eq("r.role_id", 1777215804675166209L));

            List<Message> messages = approves.stream().map(approve -> {
                Message message = new Message();
                message.setReceptionUserId(approve.getUserId());
                message.setMessageName("项目大纲驳回通知");
                message.setMessageContent("项目大纲：" + projectOutline.getProjectName() + "，请您及时修改");
                return message;
            }).toList();

            boolean inserted = messageMapper.insertBatch(messages);
            if (inserted) {
                messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
            }
        }
        return true;
    }

    /**
     * 获取审批记录信息
     *
     * @param projectOutlineId
     * @return
     */
    @Override
    public ApprovalRecordVo getApprovalInfo(Long projectOutlineId) {
        ApprovalRecordVo approvalRecordVo = approvalRecordMapper.selectVoOne(
            Wrappers.<ApprovalRecord>lambdaQuery()
                .apply("approval_info_id = (select approval_info_id from approval_info where object_id = {0})", projectOutlineId)
//                .orderByDesc(ApprovalRecord::getApprovalNode)
                .orderByDesc(ApprovalRecord::getCreateTime)
                .last("limit 1")
        );
        if (Objects.isNull(approvalRecordVo)) {
            throw new BaseException("未找到审批记录");
        }
        return approvalRecordVo;
    }
}
