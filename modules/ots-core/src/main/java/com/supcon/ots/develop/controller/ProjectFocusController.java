package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.ProjectFocusBo;
import com.supcon.ots.develop.domain.vo.ProjectFocusVo;
import com.supcon.ots.develop.service.IProjectFocusService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目重点说明
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/projectFocus")
public class ProjectFocusController extends BaseController {

    private final IProjectFocusService projectFocusService;

    /**
     * 查询项目重点说明列表
     */
    @SaCheckPermission("develop:projectFocus:list")
    @GetMapping("/list/{projectId}")
    public TableDataInfo<ProjectFocusVo> list(@PathVariable Long projectId, PageQuery pageQuery) {
        return projectFocusService.queryPageList(projectId, pageQuery);
    }


    /**
     * 获取项目重点说明详细信息
     *
     * @param projectFocusId 主键
     */
    @SaCheckPermission("develop:projectFocus:query")
    @GetMapping("/{projectFocusId}")
    public R<ProjectFocusVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long projectFocusId) {
        return R.ok(projectFocusService.queryById(projectFocusId));
    }

    /**
     * 新增项目重点说明
     */
    @SaCheckPermission("develop:projectFocus:add")
    @Log(title = "项目重点说明", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ProjectFocusBo bo) {
        return toAjax(projectFocusService.insertByBo(bo));
    }

    /**
     * 修改项目重点说明
     */
    @SaCheckPermission("develop:projectFocus:edit")
    @Log(title = "项目重点说明", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ProjectFocusBo bo) {
        return toAjax(projectFocusService.updateByBo(bo));
    }

    /**
     * 删除项目重点说明
     *
     * @param projectFocusIds 主键串
     */
    @SaCheckPermission("develop:projectFocus:remove")
    @Log(title = "项目重点说明", businessType = BusinessType.DELETE)
    @DeleteMapping("/{projectFocusIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] projectFocusIds) {
        return toAjax(projectFocusService.deleteWithValidByIds(List.of(projectFocusIds), true));
    }
}
