package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.ProjectBasicInfoSearchBo;
import com.supcon.ots.develop.domain.bo.ProjectDemandModifyBo;
import com.supcon.ots.develop.domain.vo.ProjectBasicInfoVo;
import com.supcon.ots.develop.service.IProjectBasicInfoService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 项目基础信息
 *
 * @author 张卫东
 * @date 2024-05-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/projectBasicInfo")
public class ProjectBasicInfoController extends BaseController {

    private final IProjectBasicInfoService projectBasicInfoService;


    /**
     * 查询项目基础信息列表
     */
    @SaCheckPermission("develop:projectBasicInfo:list")
    @GetMapping("/list")
    public TableDataInfo<ProjectBasicInfoVo> list(ProjectBasicInfoSearchBo bo, PageQuery pageQuery) {
        return projectBasicInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取项目基础信息详细信息
     *
     * @param projectId 主键
     */
    @SaCheckPermission("develop:projectBasicInfo:query")
    @GetMapping("/{projectId}")
    public R<ProjectBasicInfoVo> getInfo(@NotNull(message = "主键不能为空") @PathVariable Long projectId) {
        return R.ok(projectBasicInfoService.queryById(projectId));
    }

    /**
     * 保存项目需求信息
     * @param bo
     * @return
     */
    @SaCheckPermission("develop:projectBasicInfo:demandModify")
    @Log(title = "项目基础信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/modifyProjectDemand")
    public R<Void> modifyProjectDemand(@RequestBody ProjectDemandModifyBo bo) {
        return toAjax(projectBasicInfoService.modifyProjectDemand(bo));
    }

}
