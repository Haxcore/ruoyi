package com.supcon.ots.plan.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.DeptEntryVo;
import com.supcon.ots.plan.service.IDeptEntryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 部门报名表
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/deptEntry")
public class DeptEntryController extends BaseController {

    private final IDeptEntryService deptEntryService;

    /**
     * 查询部门报名表列表
     */
    @SaCheckPermission("ots:deptEntry:list")
    @GetMapping("/list")
    public TableDataInfo<DeptEntryVo> list(DeptEntrySearchBo bo, PageQuery pageQuery) {
        return deptEntryService.queryPageList(bo, pageQuery);
    }


    /**
     * 获取部门报名表详细信息
     *
     * @param entryId 主键
     */
    @SaCheckPermission("ots:deptEntry:query")
    @GetMapping("/{entryId}")
    public R<Map<String, Object>> getInfo(@NotNull(message = "主键不能为空")
                                          @PathVariable Long entryId) {
        return R.ok(deptEntryService.queryById(entryId));
    }

    /**
     * 新增部门报名人员
     */
    @SaCheckPermission("ots:deptEntry:add")
    @Log(title = "部门报名表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping
    public R<Void> add(@RequestBody DeptEntryAddBo bo) {
        return toAjax(deptEntryService.addEntryUsers(bo));
    }

    /**
     * 删除部门报名人员
     */
    @SaCheckPermission("ots:deptEntry:remove")
    @DeleteMapping("/{entryId}/{userId}")
    public R<Void> deleteDeptEntryUser(@PathVariable Long entryId, @PathVariable Long userId) {
        return toAjax(deptEntryService.deleteDeptEntryUser(entryId, userId));
    }

    /**
     * 教培人员获取项目报名列表
     *
     * @param implDate 实施年月 yyyy-MM
     */
    @SaCheckPermission("ots:deptEntry:edccGetList")
    @GetMapping("/edccGetList/{implDate}")
    public TableDataInfo<Map<String, Object>> edccGetEntryList(@PathVariable String implDate, DeptEntrySearchBo bo, PageQuery pageQuery) {
        return deptEntryService.edccGetEntryList(implDate, bo, pageQuery);
    }

    /**
     * 获取审批详情信息
     */
    @SaCheckPermission("ots:deptEntry:edccGetApprovalDetail")
    @GetMapping("/edccGetApprovalDetail/{projectImplId}")
    public R<List<Map<String, Object>>> edccGetApprovalDetail(@PathVariable Long projectImplId) {
        return R.ok(deptEntryService.edccGetApprovalDetail(projectImplId));
    }

    /**
     * 部门负责人提交报名信息
     */
    @SaCheckPermission("ots:deptEntry:submitEntry")
    @PutMapping("/submitEntry/{entryIds}")
    public R<Void> submitEntryInfo(@PathVariable List<Long> entryIds) {
        return toAjax(deptEntryService.submitEntryInfo(entryIds));
    }

    /**
     * 审批员审批部门报名表
     */
    @SaCheckPermission("ots:deptEntry:approvalEntry")
    @PutMapping("/approvalEntry")
    public R<Void> approvalEntry(@RequestBody DeptEntryApprovalBo bo) {
        return toAjax(deptEntryService.approvalEntry(bo));
    }

    /**
     * 审批员催办职场负责人
     */
    @SaCheckPermission("ots:deptEntry:urge")
    @PostMapping("/urge/{entryId}/{deptId}")
    public R<Void> urge(@PathVariable Long entryId, @PathVariable Long deptId) {
        return toAjax(deptEntryService.urge(entryId, deptId));
    }

    /**
     * 审批员发布报名信息
     */
    @SaCheckPermission("ots:deptEntry:publishEntry")
    @PostMapping("/publishEntry/{monthlyEntryId}")
    public R<Void> publishEntry(@PathVariable Long monthlyEntryId) {
        return toAjax(deptEntryService.publishEntry(monthlyEntryId));
    }

    /**
     * 获取审批意见
     */
    @SaCheckPermission("ots:deptEntry:getApprovalOpinion")
    @GetMapping("/getApprovalOpinion/{entryId}")
    public R<ApprovalRecordVo> getApprovalOpinion(@PathVariable Long entryId) {
        return R.ok(deptEntryService.getApprovalOpinion(entryId));
    }

    /**
     * 替换报名学员信息
     * @return
     */
    @PutMapping("/replaceEntryUser")
    public R<Void> replaceEntryUser(@RequestBody @Valid EntryUserReplaceBo bo) {
        return toAjax(deptEntryService.replaceEntryUser(bo));
    }

    /**
     * 新增报名学员信息
     * @return
     */
    @PostMapping("/addEntryUser")
    public R<Void> addEntryUser(@RequestBody @Valid EntryUserAddBo bo) {
        return toAjax(deptEntryService.addEntryUser(bo));
    }
}
