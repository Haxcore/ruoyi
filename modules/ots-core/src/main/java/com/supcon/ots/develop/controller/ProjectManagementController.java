package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.ProjectImplementQueryBo;
import com.supcon.ots.develop.domain.vo.*;
import com.supcon.ots.develop.service.IProjectManagementService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目管理模块（审批、实施、巡查、进度）
 *
 * @author 3362
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/projectManagement")
public class ProjectManagementController extends BaseController {

    private final IProjectManagementService projectManagementService;

    /**
     * 获取待审批项目列表
     *
     * @param projectName  项目名称
     * @param approvalType 审批类型
     * @param pageQuery    分页查询参数
     */
    @GetMapping("/getPendingApprovalProjects")
    @SaCheckPermission("develop:projectApproval:list")
    public TableDataInfo<ApprovalProjectVo> getPendingApprovalProjects(@RequestParam(required = false) String projectName,
                                                                       @RequestParam(required = false) String approvalType,
                                                                       PageQuery pageQuery) {
        return projectManagementService.queryPendingApprovalProjects(projectName, approvalType, pageQuery);
    }

    /**
     * 查询待审批项目详细信息
     *
     * @param projectId 项目id
     * @return 待审批项目详细信息
     */
    @GetMapping("/getApprovalProject/{projectId}")
    @SaCheckPermission("develop:projectApproval:query")
    public R<ApprovalProjectInfoVo> getApprovalInfoByPjId(@NotNull(message = "项目id不能为空")
                                                          @PathVariable Long projectId) {
        return R.ok(projectManagementService.queryApprovalInfoByPjId(projectId));
    }

    /**
     * 查询待实施的项目列表
     *
     * @param projectName 项目名
     * @param subjects    专业
     * @param pageQuery   分页查询参数
     * @return 项目实施列表
     */
    @GetMapping("/getImplementProjects")
    @SaCheckPermission("develop:implementProject:list")
    public TableDataInfo<ImplementProjectVo> getImplementProjectList(@RequestParam(required = false) String projectName,
                                                                     @RequestParam(required = false) List<String> subjects,
                                                                     PageQuery pageQuery) {
        return projectManagementService.queryImplementProjects(projectName, subjects, pageQuery);
    }

    /**
     * 查询待实施项目详情
     *
     * @param projectId 项目id
     * @param bo        项目实施查询bo
     * @return 实施项目详情信息
     */
    @GetMapping("/getImplementProjectInfo/{projectId}")
    @SaCheckPermission("develop:implementProject:query")
    public R<ImplementProjectInfoVo> getImplementProjectInfo(@NotNull(message = "项目id不能为空") @PathVariable Long projectId,
                                                             @Valid ProjectImplementQueryBo bo) {
        return R.ok(projectManagementService.queryImplementProjectInfo(projectId, bo));
    }

    /**
     * 查询待实施项目的实施批次、实施月份、授课批次等
     *
     * @param projectId 项目id
     */
    @GetMapping("/getImplementVar/{projectId}")
    @SaCheckPermission("develop:implementProject:query")
    public R<List<ImplementVarVo>> getImplementVarList(@NotNull(message = "项目id不能为空") @PathVariable Long projectId) {
        return R.ok(projectManagementService.queryImplementVar(projectId));
    }

    /**
     * 查询已实施的项目详情
     * @param implementRecordId 实施记录id
     * @return
     */
    @GetMapping("/getImplementedProjectInfo/{implementRecordId}")
    @SaCheckPermission("develop:implementProject:queryInfo")
    public R<ImplementProjectInfoVo> getImplementedProjectInfo(@PathVariable Long implementRecordId) {
        return R.ok(projectManagementService.queryImplementedProjectInfo(implementRecordId));
    }

    /**
     * 发布项目实施通知
     *
     * @param projectImplementId 项目实施id
     * @param courseId           课程概述Id
     */
    @PostMapping("/publish/implNotice/{projectImplementId}/{courseId}/{projectId}")
    @SaCheckPermission("develop:publish:pjImpl")
    public R<Void> publishProjectImplementNotice(@NotNull(message = "项目实施Id不能为空") @PathVariable Long projectImplementId,
                                                 @NotNull(message = "课程概述Id不能为空") @PathVariable Long courseId,
                                                 @NotNull(message = "项目Id不能为空") @PathVariable Long projectId) {
        return toAjax(projectManagementService.publishProjectImplementNotice(projectImplementId, courseId, projectId));
    }

    /**
     * 查询项目进度
     */
    @GetMapping("/getProjectSchedule")
    @SaCheckPermission("develop:implementProject:schedule")
    public TableDataInfo<ProjectScheduleInfo> getProjectSchedule(@RequestParam(required = false) String projectName,
                                                                 @RequestParam(required = false) String projectSchedule,
                                                                 PageQuery pageQuery) {
        return projectManagementService.getProjectSchedule(projectName, projectSchedule, pageQuery);
    }

}
