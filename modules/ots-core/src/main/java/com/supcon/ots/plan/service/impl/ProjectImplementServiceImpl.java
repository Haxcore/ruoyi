package com.supcon.ots.plan.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.json.utils.JsonUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.sse.utils.SseMessageUtils;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import com.supcon.ots.plan.domain.*;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.MessageVo;
import com.supcon.ots.plan.domain.vo.ProjectImplementVo;
import com.supcon.ots.plan.constants.ApprovalType;
import com.supcon.ots.plan.constants.IsChange;
import com.supcon.ots.plan.mapper.*;
import com.supcon.ots.plan.service.IProjectImplementService;
import com.supcon.system.domain.SysUser;
import com.supcon.system.domain.vo.SysUserVo;
import com.supcon.system.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 项目实施Service业务层处理
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@RequiredArgsConstructor
@Service
public class ProjectImplementServiceImpl implements IProjectImplementService {

    private final ProjectImplementMapper projectImplementMapper;

    private final ProjectInfoMapper projectInfoMapper;

    private final ImplementChangeMapper implementChangeMapper;

    private final MonthlyPlanMapper monthlyPlanMapper;

    private final ApprovalService approvalService;

    private final ApprovalRecordMapper approvalRecordMapper;

    private final SysUserMapper sysUserMapper;

    private final MessageMapper messageMapper;

    private final MonthlyEntryMapper monthlyEntryMapper;

    private final DeptEntryMapper deptEntryMapper;

    private final ApprovalFormInfoMapper approvalFormInfoMapper;


    /**
     * 查询待项目实施列表
     *
     * @param isCurrentMonth 是否只查询当前月份待实施项目
     */
    @Override
    public TableDataInfo<Map<String, Object>> queryPageList(ProjectImplementSearchBo bo, PageQuery pageQuery, Boolean isCurrentMonth) {
        QueryWrapper<ProjectInfo> lqw = Wrappers.<ProjectInfo>query()
            .like(StringUtils.isNotBlank(bo.getSubject()), "pi.subject", bo.getSubject())
            .like(StringUtils.isNotBlank(bo.getProjectName()), "pi.project_name", bo.getProjectName())
            .eq(Objects.nonNull(bo.getProjectLeader()), "pi.project_leader", bo.getProjectLeader())
            .eq("yp.plan_status", "5") //已发布
            .eq("yp.plan_year", bo.getImplementYear());
        if (isCurrentMonth) {
            lqw.apply("{0} REGEXP replace(pi.implement_month, ',', '|')", bo.getImplementMonth());
        } else {
            lqw.apply("!({0} REGEXP replace(pi.implement_month, ',', '|'))", bo.getImplementMonth());
        }
        IPage<Map<String, Object>> mapPage = projectInfoMapper.selectImplProjectPage(pageQuery.build(), lqw);
        if (!isCurrentMonth) {
            mapPage.setRecords(mapPage.getRecords().stream().filter(
                item -> Arrays.stream(((String) item.get("implementMonth")).split(","))
                    .anyMatch(implMonth -> implMonth.compareTo(bo.getImplementMonth()) > 0 || implMonth.compareTo("4") < 0)
            ).toList());
        }
        return TableDataInfo.build(mapPage);
    }

    /**
     * 查询项目实施详情
     *
     * @param projectId
     * @return
     */
    @Override
    public Map<String, Object> queryInfoById(Long projectId, Date implDate) {
        return projectInfoMapper.selectInfoById(projectId, implDate);
    }

    /**
     * 查询项目实施列表
     *
     * @param implMonth 实施年月
     * @return
     */
    @Override
    public List<ProjectImplementVo> queryImplList(String implMonth) {
//        return projectImplementMapper.selectTodayCourseList(implMonth).stream().collect(Collectors.groupingBy(item -> item.getImplDate().getDayOfMonth()));
        return projectImplementMapper.selectTodayCourseList(implMonth);
    }

    @Override
    public Boolean managerSubmit(Long monthlyPlanId) {
        MonthlyPlan monthlyPlan = monthlyPlanMapper.selectById(monthlyPlanId);
        if (monthlyPlan == null) {
            throw new BaseException("月度计划不存在");
        }

        String planYear = monthlyPlan.getPlanYear();
        String planMonth = monthlyPlan.getPlanMonth();

        List<ProjectInfo> projectInfos = projectInfoMapper.selectList(
            Wrappers.<ProjectInfo>lambdaQuery()
                .apply("yearly_plan_id = (select plan_id from ots_yearly_plan where plan_year = {0} and del_flag = '0') and {1} REGEXP replace(implement_month, ',', '|')", planYear, planMonth)
        );

        List<ProjectImplement> projectImplements = projectImplementMapper.selectList(
            Wrappers.<ProjectImplement>lambdaQuery()
                .eq(ProjectImplement::getImplMonth, planMonth)
                .in(ProjectImplement::getProjectId, projectInfos.stream().map(ProjectInfo::getProjectId).toList())
        );
        long projectCount = projectImplements.stream().map(ProjectImplement::getProjectId).distinct().count();
        if (projectCount != projectInfos.size()) {
            throw new BaseException("有项目未实施无法提交审批");
        }

        Map<Long, List<ProjectImplement>> collect = projectImplements.stream().collect(Collectors.groupingBy(ProjectImplement::getProjectId));
        collect.forEach((key, value) -> {
            long batches = value.stream().map(ProjectImplement::getBatches).distinct().count();
            ProjectInfo projectInfo = projectInfos.stream().filter(p -> Objects.equals(p.getProjectId(), key)).findFirst().get();
            if (!Objects.equals(batches, projectInfo.getMonthlyBatches())) {
                throw new BaseException(String.format("项目：%s，批次未实施完", projectInfo.getProjectName()));
            }
        });


        approvalService.approval(monthlyPlan.getFormId(), monthlyPlanId, ApprovalType.AGREE.getValue(), null);
        monthlyPlan.setPlanStatus("1");
        int updated = monthlyPlanMapper.updateById(monthlyPlan);

        // 发送消息给审批员提醒审批
        List<SysUserVo> approves = sysUserMapper.selectAllocatedList(new Page<>(), Wrappers.<SysUser>query().eq("r.role_id", 1775074222790299650L)).getRecords();

        List<Message> messages = approves.stream().map(approve -> {
            Message message = new Message();
            message.setReceptionUserId(approve.getUserId());
            message.setMessageName("月度计划审批通知");
            message.setMessageContent("年度计划：" + monthlyPlan.getPlanName() + "，请您及时审批");
            return message;
        }).toList();

        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return updated > 0 && inserted;
    }

    /**
     * 审批员审批
     *
     * @param bo
     * @return
     */
    @Override
    public Boolean approverApprove(MonthlyPlanApprovalBo bo) {
        Integer approvalType = bo.getApprovalType();
        if (approvalType.equals(ApprovalType.REFUSE.getValue()) && StringUtils.isBlank(bo.getApprovalOptions())) {
            throw new BaseException("请填写审批意见");
        }

        MonthlyPlan monthlyPlan = monthlyPlanMapper.selectById(bo.getPlanId());
        if (Objects.isNull(monthlyPlan)) {
            throw new BaseException("月度计划不存在");
        }

        approvalService.approval(monthlyPlan.getFormId(), bo.getPlanId(), approvalType, bo.getApprovalOptions());
        if (approvalType.equals(ApprovalType.AGREE.getValue())) {
            monthlyPlan.setPlanStatus("3");
        } else if (approvalType.equals(ApprovalType.REFUSE.getValue())) {
            monthlyPlan.setPlanStatus("2");

            // 发送消息给管理员提醒修改
            List<SysUserVo> approves = sysUserMapper.selectAllocatedList(new Page<>(), Wrappers.<SysUser>query().eq("r.role_id", 1777215804675166209L)).getRecords();

            List<Message> messages = approves.stream().map(approve -> {
                Message message = new Message();
                message.setReceptionUserId(approve.getUserId());
                message.setMessageName("月度计划驳回通知");
                message.setMessageContent("年度计划：" + monthlyPlan.getPlanName() + "，请您及时修改");
                return message;
            }).toList();

            boolean inserted = messageMapper.insertBatch(messages);
            if (inserted) {
                messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
            }
        }

        return monthlyPlanMapper.updateById(monthlyPlan) > 0;
    }

    /**
     * 获取审批意见
     *
     * @param monthlyPlanId
     * @return
     */
    @Override
    public ApprovalRecordVo getApprovalOpinion(Long monthlyPlanId) {
        ApprovalRecordVo approvalRecordVo = approvalRecordMapper.selectVoOne(
            Wrappers.<ApprovalRecord>lambdaQuery()
                .apply("approval_info_id = (select approval_info_id from approval_info where object_id = {0})", monthlyPlanId)
                .orderByDesc(ApprovalRecord::getApprovalNode)
                .orderByDesc(ApprovalRecord::getCreateTime)
                .last("limit 1")
        );
        if (Objects.isNull(approvalRecordVo)) {
            throw new BaseException("未找到审批记录");
        }
        return approvalRecordVo;
    }

    /**
     * 发布月度计划
     *
     * @param monthlyPlanId
     * @return
     */
    @Override
    @Transactional
    public Boolean publishMonthlyPlan(Long monthlyPlanId) {
        MonthlyPlan monthlyPlan = monthlyPlanMapper.selectById(monthlyPlanId);
        if (Objects.isNull(monthlyPlan)) {
            throw new BaseException("未找到月度计划");
        }

        //状态是否为待发布
        if (!"3".equals(monthlyPlan.getPlanStatus())) {
            throw new BaseException("月度计划状态不正确");
        }

        //修改状态为已发布
        monthlyPlan.setPlanStatus("4");
        int updated = monthlyPlanMapper.updateById(monthlyPlan);

        //生成报名表信息
        MonthlyEntry monthlyEntry = new MonthlyEntry();
        String planYear = monthlyPlan.getPlanYear();
        String planMonth = monthlyPlan.getPlanMonth();
        monthlyEntry.setName(String.format("%s年%s月份培训计划报名表", planYear, planMonth));
        monthlyEntry.setYear(planYear);
        monthlyEntry.setMonth(planMonth);
        monthlyEntryMapper.insert(monthlyEntry);

        //查询本月项目实施信息
        List<DeptEntry> deptEntries = new ArrayList<>();
        List<ProjectImplementVo> projectImplementVos = projectImplementMapper.selectVoList(
            Wrappers.<ProjectImplement>lambdaQuery()
                .apply("DATE_FORMAT(impl_date, '%Y-%m') = (SELECT concat(plan_year, '-', lpad(plan_month, 2, '0')) FROM ots_monthly_plan WHERE plan_id = {0} AND del_flag = '0')", monthlyPlanId)
        );

        //插入部门报名表信息
        projectImplementVos.forEach(projectImplementVo -> {
            String departmentHeadcount = projectImplementVo.getDepartmentHeadcount();
            for (String dept : departmentHeadcount.split("&")) {
                String[] split = dept.split("=");
                DeptEntry deptEntry = new DeptEntry();
                deptEntry.setDeptId(Long.parseLong(split[0]));
                deptEntry.setHeadcount(Long.parseLong(split[1]));
                deptEntry.setMonthlyEntryId(monthlyEntry.getEntryId());
                deptEntry.setProjectImplementId(projectImplementVo.getProjectImplementId());
                deptEntries.add(deptEntry);
            }
        });
        deptEntryMapper.insertBatch(deptEntries);

        //生成审批信息
        Long formId = approvalFormInfoMapper.selectOne(
            Wrappers.<ApprovalFormInfo>lambdaQuery()
                .eq(ApprovalFormInfo::getTableName, "ots_dept_entry")
        ).getFormId();
        deptEntries.forEach(deptEntry -> {
            approvalService.initiateApproval(formId, deptEntry.getEntryId());
        });


        //通知职场负责人月度计划
        List<Long> roleUserIds = sysUserMapper.selectUserByRoleIds(
            Wrappers.<SysUser>query()
                .in("r.role_id", 1782317776818376705L)
        ).stream().map(SysUserVo::getUserId).toList();

        HashSet<Long> userIds = new HashSet<>(roleUserIds);

        List<Message> messages = userIds.stream().map(userId -> {
            Message message = new Message();
            message.setReceptionUserId(userId);
            message.setMessageName("月度计划发布通知");
            message.setMessageContent("月度计划：" + monthlyPlan.getPlanName() + "，已发布，请及时报名");
            return message;
        }).toList();
        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return updated > 0 && inserted;
    }

    /**
     * 获取项目变更信息
     *
     * @param implDate
     * @return
     */
    @Override
    public List<Map<String, Object>> getChangeInfo(String implDate) {
        return projectImplementMapper.selectChangeInfoList(implDate.substring(0, 4), implDate.substring(5));
    }

    /**
     * 获取项目实施变更信息
     *
     * @param projectId 项目id
     * @return
     */
    @Override
    public Map<String, Map<String, Object>> getChangeInfoDetail(Long projectId, String implDate) {
        Map<String, Object> changeBefore = projectImplementMapper.selectChangeBeforeInfo(projectId, implDate);
        Map<String, Object> changeAfter = projectImplementMapper.selectChangeAfterInfo(projectId, implDate);
        Map<String, Map<String, Object>> result = new HashMap<>();
        result.put("changeBefore", changeBefore);
        result.put("changeAfter", changeAfter);
        return result;
    }

    /**
     * 删除项目实施信息
     *
     * @param projectImplementIds
     * @return
     */
    @Override
    @Transactional
    public Boolean deleteByIds(List<Long> projectImplementIds) {
        //获取变更实施的项目ID
        List<Long> changedProjectIds = projectImplementMapper.selectList(
            Wrappers.<ProjectImplement>lambdaQuery()
                .in(ProjectImplement::getProjectImplementId, projectImplementIds)
                .eq(ProjectImplement::getIsChange, IsChange.CHANGE.getValue())
        ).stream().map(ProjectImplement::getProjectId).toList();
        //删除变更实施的项目
        int deleted = projectImplementMapper.deleteBatchIds(projectImplementIds);

        //删除变更实施信息
        if (CollectionUtils.isNotEmpty(changedProjectIds)) {
            implementChangeMapper.deleteBatchIds(changedProjectIds);
            List<ProjectInfo> projectInfos = projectInfoMapper.selectList(
                Wrappers.<ProjectInfo>lambdaQuery()
                    .select(ProjectInfo::getProjectId, ProjectInfo::getImplementMonth, ProjectInfo::getPlanImplementMonth)
                    .in(ProjectInfo::getProjectId, changedProjectIds)
            );
            projectInfos.forEach(projectInfo -> projectInfo.setImplementMonth(projectInfo.getPlanImplementMonth()));
            projectInfoMapper.updateBatchById(projectInfos);
        }
        return deleted > 0;
    }

    /**
     * 获取当月每天课程数
     *
     * @param implMonth 月份 yyyy-MM
     * @return
     */
    @Override
    public Map<Integer, Long> getCourseCount(String implMonth) {
        List<ProjectImplementVo> projectImplementVos = projectImplementMapper.selectCourseListByMonth(implMonth);
        return projectImplementVos.stream().collect(Collectors.groupingBy(projectImplementVo -> projectImplementVo.getImplDate().getDayOfMonth(), Collectors.counting()));
    }

    /**
     * 修改项目实施信息
     *
     * @param bo
     * @return
     */
    @Override
    public Boolean updateByBo(ProjectImplementEditBo bo) {
        ProjectImplement update = MapstructUtils.convert(bo, ProjectImplement.class);
        return projectImplementMapper.updateById(update) > 0;
    }

    /**
     * 查询项目实施
     *
     * @param projectImplementId
     * @return
     */
    @Override
    public Map<String, Object> queryById(Long projectImplementId) {
        return projectImplementMapper.selectProjectImplementVoById(projectImplementId);
    }

    /**
     * 取消项目变更
     *
     * @param implementChangeId
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean cancelProjectChange(Long implementChangeId) {
        ImplementChange implementChange = implementChangeMapper.selectById(implementChangeId);
        if (Objects.isNull(implementChange)) {
            throw new BaseException("项目变更信息不存在");
        }
//        Long projectId = implementChange.getProjectId();
//        ProjectInfo projectInfo = projectInfoMapper.selectById(projectId);
//        List<ImplementChange> implementChanges = implementChangeMapper.selectList(
//            Wrappers.<ImplementChange>lambdaQuery()
//                .eq(ImplementChange::getProjectId, projectId)
//                .lt(ImplementChange::getImplementMonth, implementChange.getImplementMonth())
//                .orderByDesc(ImplementChange::getImplementMonth)
//                .last("limit 1")
//        );
//        if (CollectionUtils.isEmpty(implementChanges)) {
//            projectInfo.setImplementMonth(projectInfo.getPlanImplementMonth());
//        } else {
//            projectInfo.setImplementMonth(implementChanges.get(0).getImplementMonth());
//        }
//        int updated = projectInfoMapper.updateById(projectInfo);
        int updated = projectInfoMapper.update(null,
            Wrappers.<ProjectInfo>lambdaUpdate()
                .set(ProjectInfo::getImplementMonth, implementChange.getChangeBefore())
                .eq(ProjectInfo::getProjectId, implementChange.getProjectId())
        );


        int deleted = implementChangeMapper.deleteById(implementChange);
        return updated > 0 && deleted > 0;
    }

    /**
     * 查询项目课程列表
     *
     * @param projectId 项目id
     * @return
     */
    @Override
    public List<ProjectCoursesVo> getProjectCourseList(Long projectId) {
        return projectImplementMapper.selectProjectCourseList(projectId);
    }


    /**
     * 新增项目实施
     */
    @Override
    public Boolean insertByBo(ProjectImplementAddBo bo) {
        ProjectImplement add = MapstructUtils.convert(bo, ProjectImplement.class);
        ProjectInfo projectInfo = projectInfoMapper.selectById(bo.getProjectId());
        int courseCount = projectImplementMapper.selectCount(
            Wrappers.<ProjectImplement>lambdaQuery()
                .eq(ProjectImplement::getProjectId, bo.getProjectId())
                .eq(ProjectImplement::getBatches, bo.getBatches())
        ).intValue();

        int totalCourses = projectInfo.getTeachNumber().intValue();
        if (courseCount >= totalCourses) {
            throw new BaseException("该批次已实施完毕");
        }

        //设置实施月份
        add.setImplMonth(String.valueOf(DateUtil.month(bo.getImplDate()) + 1));
        add.setTotalCourses(totalCourses);
        add.setCourses(courseCount + 1);
        add.setTotalBatches(projectInfo.getTotalBatches().intValue());
        return projectImplementMapper.insert(add) > 0;
    }

    /**
     * 新增变更项目实施
     *
     * @param bo
     */
    @Override
    @Transactional
    public Boolean insertByBo(ProjectImplementChangeBo bo) {

        List<ImplementChange> projectImplements = implementChangeMapper.selectList(
            Wrappers.<ImplementChange>lambdaQuery()
                .eq(ImplementChange::getProjectId, bo.getProjectId())
                .eq(ImplementChange::getChangeDate, bo.getCurrentYearMonth())
        );
        if (CollectionUtils.isNotEmpty(projectImplements)) {
            throw new BaseException("该项目本月已变更，无法重复变更");
        }
        //更新年度中的实施月份
        ProjectInfo projectInfo = projectInfoMapper.selectById(bo.getProjectId());
        String changeType = bo.getChangeType();
        //校验实施月份
        List<Integer> planImplMonth = Arrays.stream(projectInfo.getImplementMonth().split(",")).map(Integer::parseInt).toList();
        int currentMonth = Integer.parseInt(bo.getCurrentYearMonth().substring(5, 7));
        List<Integer> impledMonth = planImplMonth.stream().filter(month -> currentMonth > 3 ? month > 3 && month < currentMonth : month > 3).toList();

        List<Integer> implMonth = Arrays.stream(bo.getImplementMonth().split(",")).map(Integer::parseInt).toList();
        if (!CollectionUtil.containsAll(implMonth, impledMonth)) {
            throw new BaseException(String.format("已实施的月份%s无法进行变更", impledMonth));
        }
        if ("3".equals(changeType)) {//项目提前
            if (!implMonth.contains(currentMonth)) {
                throw new BaseException(String.format("变更后的实施月份%s不包含%s月", implMonth, currentMonth));
            }
            if (implMonth.size() != planImplMonth.size()) {
                throw new BaseException("变更后的实施月份不能少于原计划实施月份");
            }
        } else if ("0".equals(changeType)) {//项目延期
            if (implMonth.contains(currentMonth)) {
                throw new BaseException(String.format("变更后的实施月份%s不能包含%s月", implMonth, currentMonth));
            }
            if (implMonth.size() != planImplMonth.size()) {
                throw new BaseException("变更后的实施月份不能少于原计划实施月份");
            }
        } else if ("1".equals(changeType)) {//项目撤销
            if (implMonth.contains(currentMonth)) {
                throw new BaseException(String.format("变更后的实施月份%s不能包含%s月", implMonth, currentMonth));
            }
            if (implMonth.size() >= planImplMonth.size()) {
                throw new BaseException("变更后的实施月份应少于原计划实施月份");
            }
        }

        //新增项目变更信息
        ImplementChange implementChange = new ImplementChange();
        BeanUtil.copyProperties(bo, implementChange);
        implementChange.setChangeDate(bo.getCurrentYearMonth());
        implementChange.setChangeBefore(projectInfo.getImplementMonth());
        implementChange.setChangeAfter(bo.getImplementMonth());
        int insert = implementChangeMapper.insert(implementChange);

        int update = projectInfoMapper.update(null,
            Wrappers.<ProjectInfo>lambdaUpdate()
                .set(ProjectInfo::getImplementMonth, bo.getImplementMonth())
                .eq(ProjectInfo::getProjectId, bo.getProjectId())
        );

        return update > 0 && insert > 0;
    }


}
