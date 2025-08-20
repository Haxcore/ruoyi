package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.ProjectOutlineApprovalBo;
import com.supcon.ots.develop.domain.bo.ProjectOutlineBo;
import com.supcon.ots.develop.domain.vo.ProjectOutlineVo;
import com.supcon.ots.develop.service.IProjectOutlineService;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 项目大纲
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/projectOutline")
public class ProjectOutlineController extends BaseController {

    private final IProjectOutlineService projectOutlineService;

    /**
     * 根据项目id获取项目大纲信息
     *
     * @param projectId 主键
     */
    @SaCheckPermission("develop:projectOutline:query")
    @GetMapping("/{projectId}")
    public R<ProjectOutlineVo> getInfo(@NotNull(message = "主键不能为空")
                                       @PathVariable Long projectId) {
        return R.ok(projectOutlineService.queryById(projectId));
    }

    /**
     * 保存项目大纲
     */
    @SaCheckPermission("develop:projectOutline:edit")
    @Log(title = "项目大纲", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated @RequestBody ProjectOutlineBo bo) {
        return toAjax(projectOutlineService.updateByBo(bo));
    }

    /**
     * 项目大纲参照
     */
    @Log(title = "项目大纲", businessType = BusinessType.UPDATE)
    @SaCheckPermission("develop:projectOutline:refer")
    @PutMapping("/refer/{sourceProjectId}/{destProjectId}")
    public R<Void> outlineRefer(@PathVariable Long sourceProjectId,
                                @PathVariable Long destProjectId) {
        return toAjax(projectOutlineService.refer(sourceProjectId, destProjectId));
    }

    /**
     * 提交大纲审批
     */
    @SaCheckPermission("develop:projectOutline:submit")
    @PutMapping("/submit/{projectOutlineId}")
    @Log(title = "项目大纲", businessType = BusinessType.UPDATE)
    public R<Void> submitOutline(@PathVariable Long projectOutlineId){
        return toAjax(projectOutlineService.submitOutline(projectOutlineId));
    }

    /**
     * 评审委员会审批
     */
    @PutMapping("/approval")
    @SaCheckPermission("develop:projectOutline:approval")
    @Log(title = "项目大纲", businessType = BusinessType.UPDATE)
    public R<Void> approvalOutline(@RequestBody @Validated ProjectOutlineApprovalBo bo) {
        return toAjax(projectOutlineService.approvalOutline(bo));
    }

    /**
     * 获取审批信息
     */
    @GetMapping("/approval/{projectOutlineId}")
    @SaCheckPermission("develop:projectOutline:approvalInfo")
    public R<ApprovalRecordVo> getApproval(@PathVariable Long projectOutlineId) {
        return R.ok(projectOutlineService.getApprovalInfo(projectOutlineId));
    }

}
