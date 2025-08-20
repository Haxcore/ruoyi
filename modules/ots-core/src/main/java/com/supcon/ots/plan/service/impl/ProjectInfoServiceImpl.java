package com.supcon.ots.plan.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.extra.pinyin.PinyinUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.excel.utils.ExcelUtil;
import com.supcon.common.json.utils.JsonUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.sse.utils.SseMessageUtils;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import com.supcon.ots.develop.domain.ProjectOutline;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.supcon.ots.develop.mapper.ProjectOutlineMapper;
import com.supcon.ots.plan.domain.*;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.*;
import com.supcon.ots.plan.constants.ApprovalType;
import com.supcon.ots.plan.mapper.*;
import com.supcon.ots.plan.service.IProjectInfoService;
import com.supcon.system.domain.SysUser;
import com.supcon.system.domain.vo.SysUserVo;
import com.supcon.system.mapper.SysUserMapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 项目信息Service业务层处理
 *
 * @author 张卫东
 * @date 2024-04-07
 */
@RequiredArgsConstructor
@Service
public class ProjectInfoServiceImpl implements IProjectInfoService {

    private final MessageMapper messageMapper;

    private final ApprovalInfoMapper approvalInfoMapper;

    private final ApprovalRecordMapper approvalRecordMapper;

    private final ApprovalService approvalService;

    private final ProjectInfoMapper projectInfoMapper;

    private final YearlyPlanMapper yearlyPlanMapper;

    private final SysUserMapper sysUserMapper;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    private final ProjectOutlineMapper projectOutlineMapper;

    /**
     * 查询项目信息
     */
    @Override
    public ProjectInfoVo queryById(Long projectId) {
        return projectInfoMapper.selectProjectInfoVoById(projectId);
    }

    /**
     * 查询项目信息列表
     */
    @Override
    public TableDataInfo<ProjectInfoVo> queryPageList(ProjectInfoSearchBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ProjectInfo> lqw = buildQueryWrapper(bo);
        IPage<ProjectInfoVo> projectInfoVoIPage = projectInfoMapper.selectProjectInfoVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(projectInfoVoIPage);
    }

    /**
     * 查询项目信息列表
     */
    @Override
    public List<ProjectInfoVo> queryList(ProjectInfoSearchBo bo) {
        LambdaQueryWrapper<ProjectInfo> lqw = buildQueryWrapper(bo);
        return projectInfoMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ProjectInfo> buildQueryWrapper(ProjectInfoSearchBo bo) {
        LambdaQueryWrapper<ProjectInfo> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), ProjectInfo::getProjectName, bo.getProjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectType()), ProjectInfo::getProjectType, bo.getProjectType());
        lqw.eq(bo.getProjectLeader() != null, ProjectInfo::getProjectLeader, bo.getProjectLeader());
        lqw.eq(Objects.nonNull(bo.getYearlyPlanId()), ProjectInfo::getYearlyPlanId, bo.getYearlyPlanId());
        lqw.eq(ProjectInfo::getDelFlag, "0");
        lqw.orderByDesc(ProjectInfo::getUpdateTime);
        return lqw;
    }

    /**
     * 新增项目信息
     */
    @Override
    public Boolean insertByBo(ProjectInfoAddBo bo) {
        YearlyPlan yearlyPlan = yearlyPlanMapper.selectById(bo.getYearlyPlanId());
        if (Objects.isNull(yearlyPlan)) {
            throw new BaseException("年度计划不存在，无法新增项目");
        }

        if (!yearlyPlan.getPlanStatus().equals("0")) {
            throw new BaseException("年度计划项目已确认，无法新增项目");
        }

        String subject = bo.getSubject();
        List<ProjectInfo> projectInfos = projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .eq(ProjectInfo::getYearlyPlanId, bo.getYearlyPlanId())
                .eq(ProjectInfo::getSubject, subject)
                .orderByDesc(ProjectInfo::getCreateTime)
        );



        Optional<ProjectInfo> optionalProjectInfo = projectInfos.stream().findFirst();

        List<ProjectInfo> sortedProjects = projectInfos.stream().sorted(Comparator.comparing(ProjectInfo::getCreateTime)).toList();

        int index = optionalProjectInfo.map(projectInfo -> sortedProjects.indexOf(projectInfo) + 2).orElse(1);

        ProjectInfo add = new ProjectInfo();
        BeanUtil.copyProperties(bo, add);
        String prefix = "EDCC" + DateUtil.format(new Date(), "yyyy");
        String mid = PinyinUtil.getFirstLetter(subject, "").toUpperCase();
        String suffix = String.format("%03d", index);
        add.setProjectNo(prefix + "-" + mid + "-" + suffix);


        //新增项目

        return projectInfoMapper.insert(add) > 0;
    }

    /**
     * 修改项目信息
     */
    @Override
    public Boolean updateByBo(ProjectInfoEditBo bo) {
        ProjectInfo update = MapstructUtils.convert(bo, ProjectInfo.class);
        update.setImplementMonth(update.getPlanImplementMonth());
        return projectInfoMapper.updateById(update) > 0;
    }

    /**
     * 管理员修改项目名称或leader
     *
     * @param bo
     * @return
     */
    @Override
    public Boolean updateByBo(ProjectInfoModifyBo bo) {
        Long projectId = bo.getProjectId();
        String projectName = bo.getProjectName();
        Long projectLeader = bo.getProjectLeader();
        ProjectInfo projectInfo = projectInfoMapper.selectById(projectId);

        if (StringUtils.isBlank(projectName) && Objects.isNull(projectLeader)) {
            throw new BaseException("项目名称和项目leader不能同时为空");
        }
        if (projectInfo.getStatus().compareTo("2") >= 0) {
            throw new BaseException("项目已提交，无法修改");
        }
        if (!projectInfo.getStatus().equals("1")) {
            throw new BaseException("项目未分配，无法修改");
        }

        projectInfoMapper.update(null,
            Wrappers.<ProjectInfo>lambdaUpdate()
                .set(ProjectInfo::getProjectName, projectName)
                .set(ProjectInfo::getProjectLeader, projectLeader)
                .set(ProjectInfo::getSubject, bo.getSubject())
                .eq(ProjectInfo::getProjectId, projectId)
        );

        if (!Objects.equals(bo.getSubject(), projectInfo.getSubject())) {
            regeneratedProjectNo(projectInfo.getYearlyPlanId(), bo.getSubject());
            regeneratedProjectNo(projectInfo.getYearlyPlanId(), projectInfo.getSubject());
        }

        return true;
    }

    private boolean regeneratedProjectNo(Long yearlyPlanId, String subject) {

        List<ProjectInfo> projectInfos = projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
                .eq(ProjectInfo::getSubject, subject)
                .orderByAsc(ProjectInfo::getCreateTime)
        );

        if (CollectionUtils.isEmpty(projectInfos)) {
            return true;
        }

        for (int i = 0; i < projectInfos.size(); i++) {
            ProjectInfo projectInfo = projectInfos.get(i);
            String projectNo = projectInfo.getProjectNo();
            projectInfo.setProjectNo(projectNo.substring(0, projectNo.indexOf("-") + 1) + PinyinUtil.getFirstLetter(subject, "").toUpperCase() + "-" + String.format("%03d", i + 1));
        }

        return projectInfoMapper.updateBatchById(projectInfos);
    }

    /**
     * 批量删除项目信息
     */
    @Override
    public Boolean deleteWithValidById(Long id) {
        ProjectInfo projectInfo = projectInfoMapper.selectById(id);
        projectInfoMapper.deleteById(id);

        return regeneratedProjectNo(projectInfo.getYearlyPlanId(), projectInfo.getSubject());
    }

    /**
     * 查询未分配的项目信息列表
     *
     * @param yearlyPlanId
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<ProjectInfoVo> queryUndistributedPageList(Long yearlyPlanId, PageQuery pageQuery) {
        Page<ProjectInfoVo> result = projectInfoMapper.selectVoPage(
            pageQuery.build(),
            Wrappers.<ProjectInfo>lambdaQuery()
                .select(ProjectInfo::getProjectId, ProjectInfo::getProjectName)
                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
                .eq(ProjectInfo::getStatus, "0")
        );
        return TableDataInfo.build(result);
    }

    /**
     * 分配项目给LD
     *
     * @param projectIds
     * @param leaderId
     * @return
     */
    @Override
    @Transactional
    public Boolean distributionProject(Long[] projectIds, Long leaderId) {
        //查询待分配的项目
        List<ProjectInfo> projectInfos = this.projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .select(ProjectInfo::getProjectId, ProjectInfo::getYearlyPlanId, ProjectInfo::getProjectLeader)
                .in(ProjectInfo::getProjectId, projectIds)
        );
        if (CollectionUtils.isEmpty(projectInfos)) {
            throw new BaseException("项目不存在");
        }
        projectInfos.forEach(projectInfo -> {
            projectInfo.setProjectLeader(leaderId);
            projectInfo.setStatus("1");
        });

        return projectInfoMapper.updateBatchById(projectInfos);
    }

    /**
     * 确认分配
     *
     * @param yearlyPlanId
     * @return
     */
    @Override
    @Transactional
    public Boolean confirmDistribution(Long yearlyPlanId) {
        //查询待分配的项目
        List<ProjectInfo> projectInfos = this.projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
        );

        if (CollectionUtils.isEmpty(projectInfos)) {
            throw new BaseException("年度计划未添加项目，无法确认");
        }

        //查询未分配的项目数量
        long count = projectInfos.stream().filter(projectInfo -> projectInfo.getStatus().equals("0")).count();
        if (count > 0) {
            throw new BaseException("还有项目未分配，无法确认");
        }

        //项目信息修改为待完善
        projectInfos.forEach(projectInfo -> projectInfo.setStatus("2"));
        projectInfoMapper.updateBatchById(projectInfos);

        //年度计划状态修改为待完善
        LambdaUpdateWrapper<YearlyPlan> updateWrapper = Wrappers.<YearlyPlan>lambdaUpdate()
            .set(YearlyPlan::getPlanStatus, "1")
            .eq(YearlyPlan::getPlanId, yearlyPlanId);
        yearlyPlanMapper.update(updateWrapper);

        List<Message> messages = new ArrayList<>(projectInfos.size());
        //生成消息信息，生成审批信息
        projectInfos.forEach(
            projectInfo -> {
                Message message = new Message();
                message.setReceptionUserId(projectInfo.getProjectLeader());
                message.setMessageName("年度计划项目编写通知");
                message.setMessageContent("项目：" + projectInfo.getProjectName() + "，请及时编写");
                messages.add(message);
                approvalService.initiateApproval(projectInfo.getFormId(), projectInfo.getProjectId());
            }
        );
        // 向项目leader发送消息通知编写项目
        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return inserted;
    }

    /**
     * 项目LD提交项目
     *
     * @param projectId
     * @return
     */
    @Override
    @Transactional
    public Boolean leaderSubmit(Long formId, Long projectId) {
        ApprovalInfo approvalInfo = approvalInfoMapper.selectOne(
            Wrappers.<ApprovalInfo>lambdaQuery()
                .eq(ApprovalInfo::getFormId, formId)
                .eq(ApprovalInfo::getObjectId, projectId)
        );

        if (approvalInfo.getCurrentNode() != 0) {
            throw new BaseException("请勿重复提交");
        }
        //审批起始节点
        approvalService.approval(formId, projectId, ApprovalType.AGREE.getValue(), null);
        //项目信息修改为待审批
        int updateRows = projectInfoMapper.update(
            Wrappers.<ProjectInfo>lambdaUpdate()
                .set(ProjectInfo::getStatus, "3")
                .eq(ProjectInfo::getProjectId, projectId)
        );
        // 发送消息给管理员提醒审批
        List<SysUserVo> approves = sysUserMapper.selectAllocatedList(new Page<>(), Wrappers.<SysUser>query().eq("r.role_id", 1777215804675166209L)).getRecords();
        List<Message> messages = new ArrayList<>(approves.size());
        approves.forEach(
            sysUserVo -> {
                Message message = new Message();
                message.setReceptionUserId(sysUserVo.getUserId());
                message.setMessageName("项目审批通知");
                message.setMessageContent("项目：" + projectInfoMapper.selectById(projectId).getProjectName() + "，请您及时审批");
                messages.add(message);
            }
        );
        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return updateRows > 0 && inserted;
    }

    /**
     * 项目管理员驳回项目
     *
     * @param bo
     * @return
     */
    @Override
    @Transactional
    public Boolean managerReject(RejectBo bo) {
        //审批起始节点
        approvalService.approval(bo.getFormId(), bo.getProjectId(), ApprovalType.REFUSE.getValue(), bo.getMessage());
        //项目信息修改为待审批
        ProjectInfo projectInfo = projectInfoMapper.selectById(bo.getProjectId());
        projectInfo.setStatus("4");
        int updateRows = projectInfoMapper.updateById(projectInfo);
        if (updateRows < 0) {
            throw new BaseException("项目驳回失败");
        }
        // 向项目leader发送消息通知驳回项目
        Message message = new Message();
        message.setReceptionUserId(projectInfo.getProjectLeader());
        message.setMessageName("项目驳回通知");
        message.setMessageContent("项目：" + projectInfo.getProjectName() + "已被管理员驳回，请及时修改");
        int inserted = messageMapper.insert(message);
        SseMessageUtils.sendMessage(projectInfo.getProjectLeader(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class)));
        return inserted > 0;
    }

    /**
     * 管理员提交年度计划审批
     *
     * @param yearlyPlanId
     * @return
     */
    @Override
    @Transactional
    public Boolean managerSubmit(Long yearlyPlanId) {
        //查询年度计划所有项目
        List<ProjectInfo> projectInfos = projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
        );
        if (CollectionUtils.isEmpty(projectInfos)) {
            throw new BaseException("年度计划项目为空，无法提交");
        }

        boolean anyMatch = projectInfos.stream().anyMatch(projectInfo -> !projectInfo.getStatus().equals("3") && !projectInfo.getStatus().equals("7"));
        if (anyMatch) {
            throw new BaseException("有未完善的项目，无法提交");
        }
        //年度计划发起审批
        YearlyPlan yearlyPlan = yearlyPlanMapper.selectById(yearlyPlanId);
        if (Objects.isNull(yearlyPlan)) {
            throw new BaseException("年度计划不存在");
        }
        if (!yearlyPlan.getPlanStatus().equals("1") && !yearlyPlan.getPlanStatus().equals("3")) {
            throw new BaseException("年度计划已提交，请勿重复提交");
        }

        //项目完成审批
        List<ProjectInfo> unCheckProjects = projectInfos.stream().filter(projectInfo -> projectInfo.getStatus().equals("3")).toList();
        unCheckProjects.forEach(projectInfo -> {
            projectInfo.setStatus("7");
            approvalService.approval(projectInfo.getFormId(), projectInfo.getProjectId(), ApprovalType.AGREE.getValue(), null);
        });
        projectInfoMapper.updateBatchById(unCheckProjects);

//        ApprovalInfo approvalInfo = approvalInfoMapper.selectOne(
//            Wrappers.<ApprovalInfo>lambdaQuery()
//                .eq(ApprovalInfo::getFormId, yearlyPlan.getFormId())
//                .eq(ApprovalInfo::getObjectId, yearlyPlanId)
//        );
//        if (Objects.isNull(approvalInfo)) {
//            approvalService.initiateApproval(yearlyPlan.getFormId(), yearlyPlanId);
//        }
//        approvalService.approval(yearlyPlan.getFormId(), yearlyPlanId, 1, null);
        yearlyPlan.setPlanStatus("2");
        yearlyPlanMapper.updateById(yearlyPlan);
        // 发送消息给审批员提醒审批
        List<SysUserVo> approves = sysUserMapper.selectAllocatedList(new Page<>(), Wrappers.<SysUser>query().eq("r.role_id", 1775074222790299650L)).getRecords();
        List<Message> messages = new ArrayList<>(approves.size());
        approves.forEach(
            sysUserVo -> {
                Message message = new Message();
                message.setReceptionUserId(sysUserVo.getUserId());
                message.setMessageName("年度计划审批通知");
                message.setMessageContent("年度计划：" + yearlyPlan.getPlanName() + "，请您及时审批");
                messages.add(message);
            }
        );
        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return inserted;
    }

    /**
     * 审批员审批
     *
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean approverApprove(ProjectApprovalBo bo) {
        Long projectId = bo.getProjectId();
        ProjectInfo projectInfo = projectInfoMapper.selectById(projectId);
        if (Objects.isNull(projectInfo)) {
            throw new BaseException("项目不存在");
        }
        if (!projectInfo.getStatus().equals("7")) {
            throw new BaseException("当前项目状态不是审批员待审批，不能进行打回操作");
        }
        //项目审批
        approvalService.approval(projectInfo.getFormId(), projectInfo.getProjectId(), 3, bo.getApprovalOptions());
        //修改对应项目状态
        projectInfo.setStatus("4");
        return projectInfoMapper.updateById(projectInfo) > 0;
    }

    /**
     * 审批员提交审批结果
     *
     * @param yearlyPlanId
     * @return
     */
    @Override
    @Transactional
    public Boolean submitApprovalResult(Long yearlyPlanId) {
        YearlyPlan yearlyPlan = yearlyPlanMapper.selectById(yearlyPlanId);
        List<ProjectInfo> projectInfos = projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
        );
        boolean inserted = true;

        if (projectInfos.stream().allMatch(projectInfo -> projectInfo.getStatus().equals("7"))) {
            yearlyPlan.setPlanStatus("4");
            projectInfos.forEach(projectInfo -> {
                approvalService.approval(projectInfo.getFormId(), projectInfo.getProjectId(), ApprovalType.AGREE.getValue(), null);
                projectInfo.setStatus("5");
            });
            projectInfoMapper.updateBatchById(projectInfos);
        }

        List<ProjectInfo> rejectProjects = projectInfos.stream().filter(projectInfo -> projectInfo.getStatus().equals("4")).toList();
        if (!rejectProjects.isEmpty()) {
            yearlyPlan.setPlanStatus("3");

            //发送消息给管理员提醒审批
            List<Message> messages = rejectProjects.stream().map(projectInfo -> {
                Message message = new Message();
                message.setReceptionUserId(projectInfo.getProjectLeader());
                message.setMessageName("年度计划打回通知");
                message.setMessageContent("年度计划：" + yearlyPlan.getPlanName() + "，请您及时处理");
                return message;
            }).toList();

            inserted = messageMapper.insertBatch(messages);
            if (inserted) {
                messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
            }
        }
        int updated = yearlyPlanMapper.updateById(yearlyPlan);
        return inserted && updated > 0;
    }

    /**
     * 项目管理员过去项目统计信息
     *
     * @param yearlyPlanId
     * @return
     */
    @Override
    public List<ProjectStatisticsInfoVo> getProjectStatisticsInfo(Long yearlyPlanId) {
        List<ProjectInfoVo> projectInfos = projectInfoMapper.selectVoList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
        );

        List<ProjectStatisticsInfoVo> projectStatisticsInfoVos = new ArrayList<>();
        int[] count = new int[12];
        projectInfos.forEach(projectInfoVo -> {
            String[] planImplMonth = projectInfoVo.getPlanImplementMonth().split(",");
            for (String month : planImplMonth) {
                count[Integer.parseInt(month) - 1]++;
                ProjectStatisticsInfoVo projectStatisticsInfoVo = new ProjectStatisticsInfoVo();
                projectStatisticsInfoVo.setImplMonth(month);
                projectStatisticsInfoVo.setProjectLeader(projectInfoVo.getProjectLeader());
                projectStatisticsInfoVo.setProjectName(projectInfoVo.getProjectName());
                projectStatisticsInfoVos.add(projectStatisticsInfoVo);
            }
        });

        projectStatisticsInfoVos.sort((o1, o2) -> Integer.parseInt(o1.getImplMonth()) - Integer.parseInt(o2.getImplMonth()));
        projectStatisticsInfoVos.forEach(
            projectStatisticsInfoVo -> projectStatisticsInfoVo.setCount(count[Integer.parseInt(projectStatisticsInfoVo.getImplMonth()) - 1])
        );
        return projectStatisticsInfoVos;
    }


    /**
     * 审批员审批
     *
     * @param yearlyPlanId
     * @return
     * @ }
     * //        Integer approvalType = bo.getApprovalType();
     * //        Long yearlyPlanId = bo.getYearlyPlanId();
     * //        YearlyPlan yearlyPlan = yearlyPlanMapper.selectById(yearlyPlanId);
     * //        if (yearlyPlan == null) {
     * //            throw new BaseException("年度计划不存在");
     * //        }
     * //
     * //        if (!yearlyPlan.getPlanStatus().equals("2")) {
     * //            throw new BaseException("当前年度计划状态不是待审批，不能进行审批操作");
     * //        }
     * //
     * //        if (approvalType == 2 && StringUtils.isBlank(bo.getApprovalOptions())) {
     * //            throw new BaseException("审批不通过时，审批意见不能为空");
     * //        }
     * //
     * //        //年度计划审批
     * //        approvalService.approval(yearlyPlan.getFormId(), yearlyPlan.getPlanId(), approvalType, bo.getApprovalOptions());
     * //
     * //        //修改对应年度计划的状态
     * //        if (approvalType == 1) {
     * //            yearlyPlan.setPlanStatus("4");
     * //            projectInfoMapper.update(
     * //                Wrappers.<ProjectInfo>lambdaUpdate()
     * //                    .set(ProjectInfo::getStatus, "5")
     * //                    .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
     * //            );
     * //        } else {
     * //            yearlyPlan.setPlanStatus("3");
     * //            List<Long> projectIds = projectInfoMapper.selectList(
     * //                Wrappers.<ProjectInfo>lambdaQuery()
     * //                    .select(ProjectInfo::getProjectId)
     * //                    .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
     * //            ).stream().map(ProjectInfo::getProjectId).toList();
     * //
     * //            List<ApprovalInfo> approvalInfos = approvalInfoMapper.selectList(
     * //                Wrappers.<ApprovalInfo>lambdaQuery()
     * //                    .in(ApprovalInfo::getObjectId, projectIds)
     * //            );
     * //            approvalInfos.forEach(
     * //                approvalInfo -> {
     * //                    approvalInfo.setCurrentNode(approvalInfo.getCurrentNode() - 1);
     * //                    approvalInfo.setEndState("0");
     * //                }
     * //            );
     * //            approvalInfoMapper.updateBatchById(approvalInfos);
     * //            // 发送消息给管理员提醒审批
     * //            List<SysUserVo> approves = sysUserMapper.selectAllocatedList(new Page<>(), Wrappers.<SysUser>query().eq("r.role_id", 1777215804675166209L)).getRecords();
     * //            approves.forEach(
     * //                sysUserVo -> {
     * //                    Message message = new Message();
     * //                    message.setReceptionUserId(sysUserVo.getUserId());
     * //                    message.setMessageName("年度计划驳回通知");
     * //                    message.setMessageContent("年度计划：" + yearlyPlan.getPlanName() + "，请您及时处理");
     * //                    messageMapper.insert(message);
     * //                    SseMessageUtils.sendMessage(sysUserVo.getUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class)));
     * //                }
     * //            );
     * //        }
     * //        yearlyPlanMapper.updateById(yearlyPlan);
     * return true;
     * }
     * <p>
     * /**
     * 获取年度计划审批意见
     */
    @Override
    public ApprovalRecordVo getApprovalOpinion(Long yearlyPlanId) {
        ApprovalRecordVo approvalRecordVo = approvalRecordMapper.selectVoOne(
            Wrappers.<ApprovalRecord>lambdaQuery()
                .apply("approval_info_id = (select approval_info_id from approval_info where object_id = {0})", yearlyPlanId)
//                .orderByDesc(ApprovalRecord::getApprovalNode)
                .orderByDesc(ApprovalRecord::getCreateTime)
                .last("limit 1")
        );
        if (Objects.isNull(approvalRecordVo)) {
            throw new BaseException("未找到审批记录");
        }
        return approvalRecordVo;
    }

    /**
     * 发布年度计划
     *
     * @param yearlyPlanId
     * @return
     */
    @Override
    @Transactional
    public Boolean publishYearlyPlan(Long yearlyPlanId) {
        int update = yearlyPlanMapper.update(null,
            Wrappers.<YearlyPlan>lambdaUpdate()
                .set(YearlyPlan::getPlanStatus, "5")
                .eq(YearlyPlan::getPlanId, yearlyPlanId)
                .eq(YearlyPlan::getPlanStatus, "4")
        );
        if (update != 1) {
            throw new BaseException("年度计划状态有误或年度计划不存在，发布失败");
        }

        List<ProjectInfo> projectInfos = projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
        );
        boolean flag = projectInfos.stream().anyMatch(projectInfo -> !projectInfo.getStatus().equals("5"));
        if (flag) {
            throw new BaseException("项目状态有误，发布失败");
        }
        projectInfos.forEach(projectInfo -> {
            projectInfo.setStatus("6");
//            approvalService.approval(projectInfo.getFormId(), projectInfo.getProjectId(), ApprovalType.AGREE.getValue(), null);
        });
        projectInfoMapper.updateBatchById(projectInfos);

//        int projectUpdateRows = projectInfoMapper.update(
//            Wrappers.<ProjectInfo>lambdaUpdate()
//                .set(ProjectInfo::getStatus, "6")
//                .eq(ProjectInfo::getYearlyPlanId, yearlyPlanId)
//                .eq(ProjectInfo::getStatus, "5")
//        );
//
//        if (projectInfos.size() != projectUpdateRows) {
//            throw new BaseException("项目状态有误或项目不存在，发布失败");
//        }

        //生成项目基础信息
        Boolean generated = generateProjectBasicInfo(yearlyPlanId, projectInfos);

        //通知LD、审核员、管理员、职场负责人、讲师（含兼职讲师）年度计划已发布
        List<Long> roleUserIds = sysUserMapper.selectUserByRoleIds(
            Wrappers.<SysUser>query()
                .in("r.role_id", 1777215804675166209L, 1775074222790299650L, 1782317776818376705L)
        ).stream().map(SysUserVo::getUserId).toList();
        HashSet<Long> userIds = new HashSet<>(roleUserIds);
        projectInfos.forEach(projectInfo -> {
            userIds.add(projectInfo.getProjectLeader());
            userIds.addAll(Arrays.stream(projectInfo.getTeachers().split(",")).map(Long::parseLong).toList());
        });
        List<Message> messages = userIds.stream().map(userId -> {
            Message message = new Message();
            message.setReceptionUserId(userId);
            message.setMessageName("年度计划发布通知");
            message.setMessageContent("年度计划：" + yearlyPlanMapper.selectById(yearlyPlanId).getPlanName() + "，已发布");
            return message;
        }).toList();
        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return inserted;
    }

    /**
     * 生成项目基础信息
     *
     * @param yearlyPlanId
     * @param projectInfos
     * @return
     */
    private Boolean generateProjectBasicInfo(Long yearlyPlanId, List<ProjectInfo> projectInfos) {

        boolean flag = true;

        if (CollectionUtils.isEmpty(projectInfos)) {
            return false;
        }
        YearlyPlan yearlyPlan = yearlyPlanMapper.selectById(yearlyPlanId);
        String beginYear = yearlyPlan.getPlanYear();
        String endYear = String.valueOf(Integer.parseInt(yearlyPlan.getPlanYear()) + 1);
        List<String> months = Arrays.asList("4", "5", "6", "7", "8", "9", "10", "11", "12", "1", "2", "3");
        List<ProjectBasicInfo> projectBasicInfos = projectInfos.stream().map(projectInfo -> {
            ProjectBasicInfo projectBasicInfo = new ProjectBasicInfo();
            projectBasicInfo.setYear(yearlyPlan.getPlanYear());
            StringBuilder trainingTime = new StringBuilder();
            BeanUtils.copyProperties(projectInfo, projectBasicInfo);
            List<String> implMonth = Arrays.stream(projectInfo.getImplementMonth().split(",")).toList();
            implMonth = months.stream().filter(implMonth::contains).toList();
            String beginMonth = implMonth.get(0);
            String endMonth = implMonth.get(implMonth.size() - 1);
            if (beginMonth.equals("1") || beginMonth.equals("2") || beginMonth.equals("3")) {
                trainingTime.append(endYear).append("年").append(beginMonth).append("月");
            } else {
                trainingTime.append(beginYear).append("年").append(beginMonth).append("月");
            }
            trainingTime.append("至");
            if (endMonth.equals("1") || endMonth.equals("2") || endMonth.equals("3")) {
                trainingTime.append(endYear).append("年").append(endMonth).append("月");
            } else {
                trainingTime.append(beginYear).append("年").append(endMonth).append("月");
            }
            projectBasicInfo.setYpProjectId(projectInfo.getProjectId());
            projectBasicInfo.setYear(yearlyPlan.getPlanYear());
            projectBasicInfo.setTrainingTime(trainingTime.toString());
            projectBasicInfo.setProjectId(null);
            projectBasicInfo.setStatus("0");
            return projectBasicInfo;
        }).toList();

        flag = projectBasicInfoMapper.insertBatch(projectBasicInfos) && flag;

        //生成项目大纲
        List<ProjectOutline> projectOutlines = projectBasicInfos.stream().map(projectBasicInfo -> {
            ProjectOutline projectOutline = new ProjectOutline();
            projectOutline.setProjectId(projectBasicInfo.getProjectId());
            projectOutline.setProjectName(projectOutline.getProjectName());
            return projectOutline;
        }).toList();

        flag = projectOutlineMapper.insertBatch(projectOutlines) && flag;

        ProjectOutline projectOutline = projectOutlineMapper.selectById(projectOutlines.get(0).getProjectOutlineId());
        //生成项目大纲的审批记录
        approvalService.initiateApproval(projectOutline.getFormId(), projectOutlines.stream().map(ProjectOutline::getProjectOutlineId).toList());

        return flag;
    }

    /**
     * 催办LD编写项目
     *
     * @param projectInfoId
     * @return
     */
    @Override
    public Boolean urge(Long projectInfoId) {
        ProjectInfo projectInfo = projectInfoMapper.selectById(projectInfoId);
        if (Objects.isNull(projectInfo)) {
            throw new BaseException("项目不存在，催办失败");
        }
        SysUser sysUser = sysUserMapper.selectById(projectInfo.getProjectLeader());
        if (Objects.isNull(sysUser)) {
            throw new BaseException("用户不存在，催办失败");
        }
        Message message = new Message();
        message.setReceptionUserId(sysUser.getUserId());
        message.setMessageName("项目催办");
        message.setMessageContent(String.format("项目：%s，请及时处理", projectInfo.getProjectName()));
        messageMapper.insert(message);
        SseMessageUtils.sendMessage(sysUser.getUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class)));
//        MailUtils.sendText(sysUser.getEmail(), "项目催办", "项目：" + projectInfo.getProjectName() + "，请及时处理");
//        MailUtils.sendText("zhang.weidong@supcon.net.cn", "项目催办", "项目：" + projectInfo.getProjectName() + "，请及时处理");
        return true;
    }


    @Override
    public void export(Long yearlyPlanId, HttpServletResponse response) {
        List<ProjectInfoExportVo> projectInfoExportVos = projectInfoMapper.selectExcelList(yearlyPlanId);
        int i = 1;
        for (ProjectInfoExportVo projectInfoExportVo : projectInfoExportVos) {
            projectInfoExportVo.setPlan("计划");
            if (projectInfoExportVo.getStandardClassHour() != null && projectInfoExportVo.getTotalPersonNumber() != null) {
                projectInfoExportVo.setHourMultNumber(projectInfoExportVo.getStandardClassHour() * projectInfoExportVo.getTotalPersonNumber());
            }

            projectInfoExportVo.setIndex(i++);
            if ("1".equals(projectInfoExportVo.getIsNew())) {
                projectInfoExportVo.setIsNew("⭕");
            } else {
                projectInfoExportVo.setIsNew(null);
            }
            setLeader(projectInfoExportVo);
            String teachers = projectInfoExportVo.getTeacherNames();
            if (StringUtils.isNotBlank(teachers)) {
                setTeacher(teachers.split(","), projectInfoExportVo);
            }
            if (StringUtils.isNotBlank(projectInfoExportVo.getPlanImplementMonth())) {
                extracted(projectInfoExportVo.getPlanImplementMonth().split(","), projectInfoExportVo);
            }
        }

        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("projectInfoVos", projectInfoExportVos);
        ExcelUtil.exportTemplateMultiList(hashMap, "教育培训中心年度培训办班计划.xlsx", "excel/教育培训中心年度培训办班计划.xlsx", response);
    }

    private void setLeader(ProjectInfoExportVo projectInfoExportVo) {
        String projectLeader = projectInfoExportVo.getProjectLeader();
        switch (projectLeader) {
            case "1425479189460368":
                projectInfoExportVo.setLeader1("⭕");
                break;
            case "1425478773929360":
                projectInfoExportVo.setLeader2("⭕");
                break;
            case "1425478539310480":
                projectInfoExportVo.setLeader3("⭕");
                break;
            case "3683574684512976":
                projectInfoExportVo.setLeader4("⭕");
                break;
            case "1425479016773008":
                projectInfoExportVo.setLeader5("⭕");
                break;
            case "4213430974378464":
                projectInfoExportVo.setLeader6("⭕");
                break;
            case "3513592843432656":
                projectInfoExportVo.setLeader7("⭕");
                break;
            case "3513591392826064":
                projectInfoExportVo.setLeader8("⭕");
                break;
            case "1425479119107472":
                projectInfoExportVo.setLeader9("⭕");
                break;
            default:
                break;
        }
    }

    private void setTeacher(String[] teacherNames, ProjectInfoExportVo projectInfoExportVo) {
        switch (teacherNames.length) {
            case 1:
                projectInfoExportVo.setTeacher1(teacherNames[0]);
                break;
            case 2:
                projectInfoExportVo.setTeacher1(teacherNames[0]);
                projectInfoExportVo.setTeacher2(teacherNames[1]);
                break;
            case 3:
                projectInfoExportVo.setTeacher1(teacherNames[0]);
                projectInfoExportVo.setTeacher2(teacherNames[1]);
                projectInfoExportVo.setTeacher3(teacherNames[2]);
                break;
            default:
                break;
        }
    }

    /**
     * 获取年度计划实施数据
     *
     * @param yearlyPlanId
     * @return
     */
    @Override
    public List<ProjectInfoPlanImplVo> getPlanImpl(Long yearlyPlanId) {
        List<ProjectInfoVo> projectInfoVos = projectInfoMapper.selectPlanImplList(yearlyPlanId);
        ArrayList<ProjectInfoPlanImplVo> projectInfoPlanImplVos = new ArrayList<>();
        projectInfoVos.forEach(projectInfo -> {
            ProjectInfoPlanImplVo projectInfoPlan = new ProjectInfoPlanImplVo();
            BeanUtils.copyProperties(projectInfo, projectInfoPlan);
            if (StringUtils.isNotBlank(projectInfo.getPlanImplementMonth())) {
                String[] planMonths = projectInfo.getPlanImplementMonth().split(",");
                extracted(planMonths, projectInfoPlan);
            }
            projectInfoPlan.setOrder(1);
            projectInfoPlan.setType("计划");

            ProjectInfoPlanImplVo projectInfoImpl = new ProjectInfoPlanImplVo();
            BeanUtils.copyProperties(projectInfo, projectInfoImpl);
            if (StringUtils.isNotBlank(projectInfo.getImplementMonth())) {
                String[] implMonth = projectInfo.getImplementMonth().split(",");
                extracted(implMonth, projectInfoImpl);
            }
            projectInfoImpl.setOrder(2);
            projectInfoImpl.setType("实施");

            projectInfoPlanImplVos.add(projectInfoPlan);
            projectInfoPlanImplVos.add(projectInfoImpl);
        });

        return projectInfoPlanImplVos;
    }


    private void extracted(String[] months, ProjectInfoPlanImplVo projectInfoPlanImplVo) {
        for (String month : months) {
            switch (month) {
                case "1":
                    projectInfoPlanImplVo.setOne("1");
                    break;
                case "2":
                    projectInfoPlanImplVo.setTwo("1");
                    break;
                case "3":
                    projectInfoPlanImplVo.setThree("1");
                    break;
                case "4":
                    projectInfoPlanImplVo.setFour("1");
                    break;
                case "5":
                    projectInfoPlanImplVo.setFive("1");
                    break;
                case "6":
                    projectInfoPlanImplVo.setSix("1");
                    break;
                case "7":
                    projectInfoPlanImplVo.setSeven("1");
                    break;
                case "8":
                    projectInfoPlanImplVo.setEight("1");
                    break;
                case "9":
                    projectInfoPlanImplVo.setNine("1");
                    break;
                case "10":
                    projectInfoPlanImplVo.setTen("1");
                    break;
                case "11":
                    projectInfoPlanImplVo.setEleven("1");
                    break;
                case "12":
                    projectInfoPlanImplVo.setTwelve("1");
                    break;
                default:
                    break;
            }
        }

    }

    private void extracted(String[] months, ProjectInfoExportVo projectInfoExportVo) {
        for (String month : months) {
            switch (month) {
                case "1":
                    projectInfoExportVo.setOne("⭕");
                    break;
                case "2":
                    projectInfoExportVo.setTwo("⭕");
                    break;
                case "3":
                    projectInfoExportVo.setThree("⭕");
                    break;
                case "4":
                    projectInfoExportVo.setFour("⭕");
                    break;
                case "5":
                    projectInfoExportVo.setFive("⭕");
                    break;
                case "6":
                    projectInfoExportVo.setSix("⭕");
                    break;
                case "7":
                    projectInfoExportVo.setSeven("⭕");
                    break;
                case "8":
                    projectInfoExportVo.setEight("⭕");
                    break;
                case "9":
                    projectInfoExportVo.setNine("⭕");
                    break;
                case "10":
                    projectInfoExportVo.setTen("⭕");
                    break;
                case "11":
                    projectInfoExportVo.setEleven("⭕");
                    break;
                case "12":
                    projectInfoExportVo.setTwelve("⭕");
                    break;
                default:
                    break;
            }
        }
    }
}
