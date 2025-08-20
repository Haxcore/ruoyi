package com.supcon.ots.plan.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.excel.core.ExcelResult;
import com.supcon.common.excel.utils.ExcelUtil;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.ProjectInfoPlanImplVo;
import com.supcon.ots.plan.domain.vo.ProjectInfoVo;
import com.supcon.ots.plan.domain.vo.ProjectStatisticsInfoVo;
import com.supcon.ots.plan.listener.ProjectInfoImportListener;
import com.supcon.ots.plan.service.IProjectInfoService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collections;
import java.util.List;

/**
 * 年度计划项目信息
 *
 * @author 张卫东
 * @date 2024-04-07
 */
@Slf4j
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/projectInfo")
public class ProjectInfoController extends BaseController {

    private final IProjectInfoService projectInfoService;

    /**
     * 查询项目信息列表
     */
    @SaCheckPermission("ots:projectInfo:list")
    @GetMapping("/list")
    public TableDataInfo<ProjectInfoVo> list(@Valid ProjectInfoSearchBo bo, PageQuery pageQuery) {
        return projectInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询未分配的项目信息列表
     */
    @SaCheckPermission("ots:undistributedProjectInfo:list")
    @GetMapping("/undistributedList")
    public TableDataInfo<ProjectInfoVo> undistributedList(@NotNull(message = "年度计划id不能为空") Long yearlyPlanId, PageQuery pageQuery) {
        return projectInfoService.queryUndistributedPageList(yearlyPlanId, pageQuery);
    }

    /**
     * 分配项目
     */
    @SaCheckPermission("ots:projectInfo:distribution")
    @PostMapping("/distribution/{projectIds}/{leaderId}")
    public R<Void> distribution(@NotNull(message = "项目id不能为空") @PathVariable Long[] projectIds,
                                @NotNull(message = "项目leaderId不能为空") @PathVariable Long leaderId) {
        return toAjax(projectInfoService.distributionProject(projectIds, leaderId));
    }

    /**
     * 导入项目数据
     *
     * @param file 导入文件
     */
    @Log(title = "项目信息", businessType = BusinessType.IMPORT)
    @SaCheckPermission("ots:projectInfo:import")
    @PostMapping(value = "/importData/{yearlyPlanId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<Void> importData(@RequestPart("file") MultipartFile file, @PathVariable("yearlyPlanId") Long yearlyPlanId) throws Exception {
        ExcelResult<ProjectInfoVo> result = ExcelUtil.importExcel(file.getInputStream(), ProjectInfoVo.class, new ProjectInfoImportListener(yearlyPlanId));
        return R.ok(result.getAnalysis());
    }

    /**
     * 确认分配
     *
     * @return
     */
    @PostMapping("/confirmDistribution/{yearlyPlanId}")
    @SaCheckPermission("ots:projectInfo:confirmDistribution")
    public R<Void> confirmDistribution(@NotNull(message = "年度计划id不能为空") @PathVariable Long yearlyPlanId) {
        return toAjax(projectInfoService.confirmDistribution(yearlyPlanId));
    }

    /**
     * 项目LD提交项目
     *
     * @return
     */
    @PostMapping("/leaderSubmit/{formId}/{projectId}")
    @SaCheckPermission("ots:projectInfo:leaderSubmit")
    public R<Void> leaderSubmit(@NotNull(message = "表单id不能为空") @PathVariable Long formId,
                                @NotNull(message = "项目id不能为空") @PathVariable Long projectId) {
        return toAjax(projectInfoService.leaderSubmit(formId, projectId));
    }

    /**
     * 项目管理员驳回项目
     *
     * @return
     */
    @PostMapping("/managerReject")
    @SaCheckPermission("ots:projectInfo:managerReject")
    public R<Void> leaderReject(@Validated @RequestBody RejectBo bo) {
        return toAjax(projectInfoService.managerReject(bo));
    }

    /**
     * 项目管理员获取项目统计信息
     */
    @GetMapping("/getProjectStatisticsInfo/{yearlyPlanId}")
    public R<List<ProjectStatisticsInfoVo>> getProjectStatisticsInfo(@NotNull(message = "年度计划id不能为空") @PathVariable Long yearlyPlanId) {
        return R.ok(projectInfoService.getProjectStatisticsInfo(yearlyPlanId));
    }

    /**
     * 项目管理员提交审批
     */
    @PostMapping("/managerSubmit/{yearlyPlanId}")
    @SaCheckPermission("ots:projectInfo:managerSubmit")
    public R<Void> managerSubmit(@NotNull(message = "项目id不能为空") @PathVariable Long yearlyPlanId) {
        return toAjax(projectInfoService.managerSubmit(yearlyPlanId));
    }

    /**
     * 审批员审批
     */
    @PostMapping("/approverApprove")
    @SaCheckPermission("ots:projectInfo:approverApprove")
    public R<Void> approverApprove(@Validated @RequestBody ProjectApprovalBo bo) {
        return toAjax(projectInfoService.approverApprove(bo));
    }

    /**
     * 提交审批结果
     */
    @PostMapping("/submitApprovalResult/{yearlyPlanId}")
    public R<Void> submitApprovalResult(@NotNull(message = "项目id不能为空") @PathVariable Long yearlyPlanId) {
        return toAjax(projectInfoService.submitApprovalResult(yearlyPlanId));
    }

    /**
     * 获取审批意见
     */
    @GetMapping("/getApprovalOpinion/{yearlyPlanId}")
    @SaCheckPermission("ots:projectInfo:getApprovalOpinion")
    public R<ApprovalRecordVo> getApprovalOpinion(@NotNull(message = "项目id不能为空")
                                                  @PathVariable Long yearlyPlanId) {
        return R.ok(projectInfoService.getApprovalOpinion(yearlyPlanId));
    }

    /**
     * 发布年度计划
     */
    @PostMapping("/publishYearlyPlan/{yearlyPlanId}")
    @SaCheckPermission("ots:projectInfo:publishYearlyPlan")
    public R<Void> publishYearlyPlan(@NotNull(message = "项目id不能为空") @PathVariable Long yearlyPlanId) {
        return toAjax(projectInfoService.publishYearlyPlan(yearlyPlanId));
    }

    /**
     * 催办
     */
    @PostMapping("/urge/{projectInfoId}")
    @SaCheckPermission("ots:projectInfo:urge")
    public R<Void> urge(@NotNull(message = "项目id不能为空") @PathVariable Long projectInfoId) {
        return toAjax(projectInfoService.urge(projectInfoId));
    }

    /**
     * 下载导入项目信息模板
     */
    @PostMapping("/importTemplate")
    public void exportTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(Collections.emptyList(), "项目信息", ProjectInfoVo.class, response);
    }

    /**
     * 获取项目信息详细信息
     *
     * @param projectId 主键
     */
    @SaCheckPermission("ots:projectInfo:query")
    @GetMapping("/{projectId}")
    public R<ProjectInfoVo> getInfo(@NotNull(message = "项目id不能为空")
                                    @PathVariable Long projectId) {
        return R.ok(projectInfoService.queryById(projectId));
    }



    /**
     * 新增项目信息
     *
     * @param bo
     */
    @SaCheckPermission("ots:projectInfo:add")
    @Log(title = "项目信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody ProjectInfoAddBo bo) {
        return toAjax(projectInfoService.insertByBo(bo));
    }


    /**
     * 修改项目信息
     */
    @SaCheckPermission("ots:projectInfo:edit")
    @Log(title = "项目信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated @RequestBody ProjectInfoEditBo bo) {
        return toAjax(projectInfoService.updateByBo(bo));
    }

    /**
     * 管理员修改项目信息
     */
    @SaCheckPermission("ots:projectInfo:managerModify")
    @Log(title = "项目信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/managerModify")
    public R<Void> modify(@RequestBody ProjectInfoModifyBo bo) {
        return toAjax(projectInfoService.updateByBo(bo));
    }

    /**
     * 删除项目信息
     *
     * @param projectId
     */
    @SaCheckPermission("ots:projectInfo:remove")
    @Log(title = "项目信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{projectId}")
    public R<Void> remove(@NotNull(message = "主键不能为空")
                          @PathVariable Long projectId) {
        return toAjax(projectInfoService.deleteWithValidById(projectId));
    }

    /**
     * 导出项目信息
     */
    @SaCheckPermission("ots:projectInfo:export")
    @Log(title = "项目信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export/{yearlyPlanId}")
    public void export(@PathVariable Long yearlyPlanId, HttpServletResponse response) {
        projectInfoService.export(yearlyPlanId, response);
    }

    /**
     * 导出项目信息
     */
    @SaCheckPermission("ots:projectInfo:export")
    @Log(title = "项目信息", businessType = BusinessType.EXPORT)
    @GetMapping("/export/{yearlyPlanId}")
    public void preview(@PathVariable Long yearlyPlanId, HttpServletResponse response) {
        projectInfoService.export(yearlyPlanId, response);
    }

    /**
     * 获取计划实施数据
     */
    @GetMapping("/planImpl/{yearlyPlanId}")
    @SaCheckPermission("ots:projectInfo:planImpl")
    public R<List<ProjectInfoPlanImplVo>> getPlanImpl(@PathVariable Long yearlyPlanId) {
        return R.ok(projectInfoService.getPlanImpl(yearlyPlanId));
    }
}
