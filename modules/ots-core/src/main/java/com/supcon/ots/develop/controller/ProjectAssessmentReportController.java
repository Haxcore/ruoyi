package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.ProjectAssessmentReportBo;
import com.supcon.ots.develop.domain.vo.ProjectAssessmentReportVo;
import com.supcon.ots.develop.service.IProjectAssessmentReportService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 项目评估报告
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/projectAssessmentReport")
public class ProjectAssessmentReportController extends BaseController {

    private final IProjectAssessmentReportService projectAssessmentReportService;

    /**
     * 获取项目评估报告详细信息
     *
     * @param projectId 主键
     */
    @SaCheckPermission("develop:projectAssessmentReport:query")
    @GetMapping("/{projectId}")
    public R<ProjectAssessmentReportVo> getInfo(@NotNull(message = "主键不能为空")
                                        @PathVariable Long projectId) {
        return R.ok(projectAssessmentReportService.queryByProjectId(projectId));
    }

    /**
     * 保存项目评估报告
     */
    @SaCheckPermission("develop:projectAssessmentReport:edit")
    @Log(title = "项目评估报告", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Valid @RequestBody ProjectAssessmentReportBo bo) {
        return toAjax(projectAssessmentReportService.saveByBo(bo));
    }

}
