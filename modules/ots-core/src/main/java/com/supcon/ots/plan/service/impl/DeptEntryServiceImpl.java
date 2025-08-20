package com.supcon.ots.plan.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.json.utils.JsonUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.common.sse.utils.SseMessageUtils;
import com.supcon.ots.plan.constants.ChangeType;
import com.supcon.ots.plan.domain.*;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.DeptEntryVo;
import com.supcon.ots.plan.domain.vo.MessageVo;
import com.supcon.ots.plan.domain.vo.ProjectImplementVo;
import com.supcon.ots.plan.constants.ApprovalType;
import com.supcon.ots.plan.mapper.*;
import com.supcon.ots.plan.service.IDeptEntryService;
import com.supcon.system.domain.SysUser;
import com.supcon.system.domain.vo.SysUserVo;
import com.supcon.system.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 部门报名表Service业务层处理
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@RequiredArgsConstructor
@Service
public class DeptEntryServiceImpl implements IDeptEntryService {

    private final DeptEntryMapper baseMapper;

    private final MonthlyEntryMapper monthlyEntryMapper;

    private final ApprovalService approvalService;

    private final MessageMapper messageMapper;

    private final ApprovalRecordMapper approvalRecordMapper;

    private final SysUserMapper sysUserMapper;

    private final ImplementChangeMapper implementChangeMapper;

    private final ProjectImplementMapper projectImplementMapper;

    /**
     * 查询部门报名表
     */
    @Override
    public Map<String, Object> queryById(Long entryId){
        Map<String, Object> result = baseMapper.selectEntryById(entryId);
        List<Map<String, Object>> userInfo = baseMapper.selectUserList((String) result.get("entryUser"));
        result.put("userInfo",userInfo);
        return result;
    }

    /**
     * 查询部门报名表列表
     */
    @Override
    public TableDataInfo<DeptEntryVo> queryPageList(DeptEntrySearchBo bo, PageQuery pageQuery) {
        Page<DeptEntryVo> result = baseMapper.selectEntryList(pageQuery.build(), bo, LoginHelper.getDeptId());
        return TableDataInfo.build(result);
    }

    /**
     * 添加报名人员
     *
     * @return
     */
    @Override
    public Boolean addEntryUsers(DeptEntryAddBo bo) {
        Long entryId = bo.getEntryId();
        String[] userIds = bo.getUserIds().split(",");
        DeptEntry deptEntry = baseMapper.selectById(entryId);

        if (Objects.isNull(deptEntry)) {
            throw new BaseException("部门报名表不存在");
        }

        String entryUser = deptEntry.getEntryUser();
        if (StringUtils.isBlank(entryUser)) {
            deptEntry.setEntryUser(bo.getUserIds());
        } else {
            String[] entryUsers = entryUser.split(",");
            Set<String> entryUserSet = CollectionUtil.unionDistinct(Arrays.asList(entryUsers), Arrays.asList(userIds));
            deptEntry.setEntryUser(String.join(",", entryUserSet));
        }
        if (deptEntry.getEntryUser().split(",").length > deptEntry.getHeadcount()) {
            throw new BaseException(String.format("报名人数不能大于%d", deptEntry.getHeadcount()));
        }
        return baseMapper.updateById(deptEntry) > 0;
    }

    /**
     * 教培人员获取项目报名列表
     *
     * @param bo
     * @return
     */
    @Override
    public TableDataInfo<Map<String, Object>> edccGetEntryList(String implDate, DeptEntrySearchBo bo, PageQuery pageQuery) {
        Page<Map<String,Object>> result = baseMapper.edccGetEntryList(pageQuery.build(), implDate, bo);
        if (result.getRecords().isEmpty()) {
            return TableDataInfo.build();
        }
        List<Long> projectImplementIds = result.getRecords().stream().map(map -> (Long) map.get("projectImplementId")).toList();
        List<DeptEntry> deptEntries = baseMapper.selectList(
            Wrappers.<DeptEntry>lambdaQuery()
                .in(DeptEntry::getProjectImplementId, projectImplementIds)
        );
        MonthlyEntry monthlyEntry = monthlyEntryMapper.selectOne(
            Wrappers.<MonthlyEntry>lambdaQuery()
                .apply("entry_id = (select distinct monthly_entry_id from ots_dept_entry where project_implement_id = {0})", result.getRecords().get(0).get("projectImplementId"))
        );
        result.getRecords().forEach(map -> {
            Long projectImplementId = (Long) map.get("projectImplementId");
            if (deptEntries.stream().allMatch(deptEntry -> Objects.equals(projectImplementId, deptEntry.getProjectImplementId()) && deptEntry.getStatus().equals("3")) && monthlyEntry.getStatus().equals("2")) {
                map.put("status", 2);//已发布
            }  else if (deptEntries.stream().allMatch(deptEntry -> Objects.equals(projectImplementId, deptEntry.getProjectImplementId()) && deptEntry.getStatus().equals("3")) && !monthlyEntry.getStatus().equals("2")) {
                map.put("status", 1);//待发布
            } else {
                map.put("status", 0);//审批中
            }
        });
        return TableDataInfo.build(result);
    }

    /**
     * 删除部门报名人员
     *
     * @param entryId
     * @param userId
     * @return
     */
    @Override
    public Boolean deleteDeptEntryUser(Long entryId, Long userId) {
        DeptEntry deptEntry = baseMapper.selectById(entryId);
        if (Objects.isNull(deptEntry)) {
            throw new BaseException("部门报名不存在");
        }
        String entryUser = deptEntry.getEntryUser();
        String[] entryUsers = entryUser.split(",");
        Set<String> entryUserSet = new HashSet<>(Arrays.asList(entryUsers));
        entryUserSet.remove(userId.toString());
        deptEntry.setEntryUser(String.join(",", entryUserSet));
        return baseMapper.updateById(deptEntry) > 0;
    }

    /**
     * 教培人员获取项目报名详情
     *
     * @param projectImplId
     * @return
     */
    @Override
    public List<Map<String, Object>> edccGetApprovalDetail(Long projectImplId) {
        List<Map<String, Object>> infoList = baseMapper.edccGetEntryListByImplId(projectImplId);
        Map<String, List<Map<String, Object>>> groupByDept = infoList.stream()
            .collect(Collectors.groupingBy(item -> String.valueOf(item.get("deptId")),
                HashMap::new,
                Collectors.toList()));

        List<Map<String, Object>> result = infoList.stream().map(map -> {
            Map<String, Object> hashMap = new HashMap<>(map);
            hashMap.remove("userName");
            hashMap.remove("nickName");
            return hashMap;
        }).distinct().toList();

        result.forEach(map -> {
            map.put("userInfo", groupByDept.get(map.get("deptId").toString()).stream().map(item -> {
                HashMap<String, Object> stringObjectHashMap = new HashMap<>();
                stringObjectHashMap.put("userName", item.get("userName"));
                stringObjectHashMap.put("nickName", item.get("nickName"));
                stringObjectHashMap.put("deptName", item.get("deptName"));
                return stringObjectHashMap;
            }).toList());
        });
        return result;
    }

    /**
     * 部门负责人提交报名信息
     *
     * @param entryIds
     * @return
     */
    @Override
    @Transactional
    public Boolean submitEntryInfo(List<Long> entryIds) {
        List<DeptEntry> deptEntries = baseMapper.selectList(
            Wrappers.<DeptEntry>lambdaQuery()
                .in(DeptEntry::getEntryId, entryIds)
        );

        deptEntries.forEach(deptEntry -> {
            if (StringUtils.isBlank(deptEntry.getEntryUser()) || deptEntry.getEntryUser().split(",").length != deptEntry.getHeadcount()) {
                throw new BaseException("部门报名人员未填写完整");
            }
            if (!"0".equals(deptEntry.getStatus()) && !"2".equals(deptEntry.getStatus())) {
                throw new BaseException("部门报名已提交，请勿重复提交");
            }
            approvalService.approval(deptEntry.getFormId(), deptEntry.getEntryId(), ApprovalType.AGREE.getValue(), "部门报名");
            //修改部门报名表状态
            deptEntry.setStatus("1");
        });
        return baseMapper.updateBatchById(deptEntries);
    }

    /**
     * 审批员审批报名信息
     *
     * @param bo
     * @return
     */
    @Override
    public Boolean approvalEntry(DeptEntryApprovalBo bo) {
        Integer approvalType = bo.getApprovalType();
        Long deptId = bo.getDeptId();
        if (approvalType.equals(ApprovalType.REFUSE.getValue()) && StringUtils.isBlank(bo.getApprovalOptions())) {
            throw new BaseException("请填写审批意见");
        }

        DeptEntry deptEntry = baseMapper.selectById(bo.getEntryId());
        if (Objects.isNull(deptEntry)) {
            throw new BaseException("部门报名信息不存在");
        }

        if (!"1".equals(deptEntry.getStatus())) {
            throw new BaseException("报名表状态有误，无法审批");
        }

        approvalService.approval(deptEntry.getFormId(), bo.getEntryId(), approvalType, bo.getApprovalOptions());
        if (approvalType.equals(ApprovalType.AGREE.getValue())) {
            deptEntry.setStatus("3");
        } else if (approvalType.equals(ApprovalType.REFUSE.getValue())) {
            deptEntry.setStatus("2");

            // 发送消息给职场负责人修改
            List<Long> userIds = baseMapper.selectUserByDeptAndRole(deptId, 1777215804675166209L);

            List<Message> messages = userIds.stream().map(userId -> {
                Message message = new Message();
                message.setReceptionUserId(userId);
                message.setMessageName("部门报名信息驳回通知");
                message.setMessageContent("报名信息已驳回，请您及时修改");
                return message;
            }).toList();

            boolean inserted = messageMapper.insertBatch(messages);
            if (inserted) {
                messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
            }
        }
        baseMapper.updateById(deptEntry);

        List<DeptEntry> deptEntries = baseMapper.selectList(
            Wrappers.<DeptEntry>lambdaQuery()
                .apply("monthly_entry_id = (select monthly_entry_id from ots_dept_entry where entry_id = {0})", bo.getEntryId())
        );
        if (deptEntries.stream().allMatch(entry -> "3".equals(entry.getStatus()))) {
            monthlyEntryMapper.update(null,
                Wrappers.<MonthlyEntry>lambdaUpdate()
                    .set(MonthlyEntry::getStatus, "1")
                    .eq(MonthlyEntry::getEntryId, deptEntries.stream().findFirst().get().getMonthlyEntryId())
            );
        }
        return true;
    }

    /**
     * 部门负责人催促报名信息
     *
     * @param deptId
     * @return
     */
    @Override
    public Boolean urge(Long entryId, Long deptId) {
        DeptEntry deptEntry = baseMapper.selectById(entryId);
        if (Objects.isNull(deptEntry)) {
            throw new BaseException("报名表不存在，催办失败");
        }

        List<Long> userIds = baseMapper.selectUserByDeptAndRole(deptId, 1782317776818376705L);

        if (CollectionUtils.isEmpty(userIds)) {
            throw new BaseException("用户不存在，催办失败");
        }

        List<Message> messages = userIds.stream().map(userId -> {
            Message message = new Message();
            message.setReceptionUserId(userId);
            message.setMessageName("部门报名表催办通知");
            message.setMessageContent("请及时填写部门报名信息");
            return message;
        }).toList();

        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return true;
    }

    /**
     * 发布项目报名表
     *
     * @param monthlyEntryId
     * @return
     */
    @Override
    public Boolean publishEntry(Long monthlyEntryId) {
        MonthlyEntry monthlyEntry = monthlyEntryMapper.selectById(monthlyEntryId);
        if (Objects.isNull(monthlyEntry)) {
            throw new BaseException("项目报名表不存在，发布失败");
        }
        if (!monthlyEntry.getStatus().equals("1")) {
            throw new BaseException("项目报名表状态有误，发布失败");
        }
        monthlyEntry.setStatus("2");

        //通知职场负责人月度报名表已发布
        List<Long> roleUserIds = sysUserMapper.selectUserByRoleIds(
            Wrappers.<SysUser>query()
                .in("r.role_id", 1782317776818376705L)
        ).stream().map(SysUserVo::getUserId).toList();

        HashSet<Long> userIds = new HashSet<>(roleUserIds);

        List<Message> messages = userIds.stream().map(userId -> {
            Message message = new Message();
            message.setReceptionUserId(userId);
            message.setMessageName("报名表发布通知");
            message.setMessageContent("报名表：" + monthlyEntry.getName() + "，已发布，请相关人员按时参加培训");
            return message;
        }).toList();
        boolean inserted = messageMapper.insertBatch(messages);
        if (inserted) {
            messages.forEach(message -> SseMessageUtils.sendMessage(message.getReceptionUserId(), JsonUtils.toJsonString(MapstructUtils.convert(message, MessageVo.class))));
        }
        return monthlyEntryMapper.updateById(monthlyEntry) > 0;
    }

    /**
     * 获取审批意见
     *
     * @param entryId
     * @return
     */
    @Override
    public ApprovalRecordVo getApprovalOpinion(Long entryId) {
        ApprovalRecordVo approvalRecordVo = approvalRecordMapper.selectVoOne(
            Wrappers.<ApprovalRecord>lambdaQuery()
                .apply("approval_info_id = (select approval_info_id from approval_info where object_id = {0})", entryId)
                .orderByDesc(ApprovalRecord::getApprovalNode)
                .orderByDesc(ApprovalRecord::getCreateTime)
                .last("limit 1")
        );
        if (Objects.isNull(approvalRecordVo)) {
            throw new BaseException("未找到审批记录");
        }
        return approvalRecordVo;
    }

    @Override
    public Boolean replaceEntryUser(EntryUserReplaceBo bo) {
        Long replaceUserId = bo.getReplaceUserId();
        Long sourceUserId = bo.getSourceUserId();
        Long deptId = bo.getDeptId();
        Long projectImplementId = bo.getProjectImplementId();
        SysUser replaceUser = sysUserMapper.selectById(replaceUserId);
        SysUser sourceUser = sysUserMapper.selectById(sourceUserId);
        if (!Objects.equals(deptId, replaceUser.getDeptId())) {
            throw new BaseException("替换的学员非本部门，无法替换");
        }

        DeptEntry deptEntry = baseMapper.selectOne(
            Wrappers.<DeptEntry>lambdaQuery()
                .eq(DeptEntry::getProjectImplementId, projectImplementId)
                .eq(DeptEntry::getDeptId, deptId)
        );

        deptEntry.setEntryUser(deptEntry.getEntryUser().replace(sourceUserId.toString(), replaceUserId.toString()));

        baseMapper.updateById(deptEntry);

        // 保存学员变更记录
        ProjectImplementVo projectImplementVo = projectImplementMapper.selectVoById(projectImplementId);

        ImplementChange implementChange = new ImplementChange();
        implementChange.setProjectId(projectImplementVo.getProjectId());
        implementChange.setBeforeObjectId(sourceUserId.toString());
        implementChange.setAfterObjectId(replaceUserId.toString());
        implementChange.setChangeBefore(sourceUser.getNickName());
        implementChange.setChangeAfter(replaceUser.getNickName());
        implementChange.setChangeType(ChangeType.LEARNER_CHANGE);

        return implementChangeMapper.insert(implementChange) > 0;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean addEntryUser(EntryUserAddBo bo) {
        Long projectImplementId = bo.getProjectImplementId();
        List<String> userIds = Arrays.stream(bo.getUserIds().split(",")).toList();
        List<SysUser> sysUsers = sysUserMapper.selectBatchIds(userIds);

        List<DeptEntry> deptEntries = baseMapper.selectList(
            Wrappers.<DeptEntry>lambdaQuery()
                .eq(DeptEntry::getProjectImplementId, projectImplementId)
        ).stream().toList();

        deptEntries.forEach(deptEntry -> {
            List<SysUser> sysUserByDept = sysUsers.stream().filter(sysUser -> sysUser.getDeptId().equals(deptEntry.getDeptId())).toList();
            if (CollectionUtils.isNotEmpty(sysUserByDept)) {
                sysUsers.removeAll(sysUserByDept);
                String userIdStr = sysUserByDept.stream().map(e -> String.valueOf(e.getUserId())).collect(Collectors.joining(","));
                deptEntry.setEntryUser(deptEntry.getEntryUser() + "," + userIdStr);
            }
        });

        baseMapper.updateBatchById(deptEntries);


        Long monthlyEntryId = deptEntries.stream().findFirst().get().getMonthlyEntryId();

        Map<Long, List<SysUser>> usersGroupByDept = sysUsers.stream().collect(Collectors.groupingBy(SysUser::getDeptId));

        List<DeptEntry> deptEntriesAdd = new ArrayList<>(usersGroupByDept.size());
        usersGroupByDept.forEach((deptId, users) -> {
            DeptEntry deptEntry = new DeptEntry();
            deptEntry.setProjectImplementId(projectImplementId);
            deptEntry.setMonthlyEntryId(monthlyEntryId);
            deptEntry.setDeptId(deptId);
            deptEntry.setEntryUser(users.stream().map(e -> String.valueOf(e.getUserId())).collect(Collectors.joining(",")));
            deptEntry.setHeadcount((long) users.size());
            deptEntriesAdd.add(deptEntry);
        });
        baseMapper.insertBatch(deptEntriesAdd);

        // 保存学员变更记录
        ProjectImplementVo projectImplementVo = projectImplementMapper.selectVoById(projectImplementId);

        List<ImplementChange> implementChanges = sysUsers.stream().map(user -> {
            ImplementChange implementChange = new ImplementChange();
            implementChange.setProjectId(projectImplementVo.getProjectId());
            implementChange.setAfterObjectId(user.getUserId().toString());
            implementChange.setChangeAfter(user.getNickName());
            implementChange.setChangeType(ChangeType.LEARNER_ADD);
            return implementChange;
        }).toList();

        return implementChangeMapper.insertBatch(implementChanges);
    }
}

