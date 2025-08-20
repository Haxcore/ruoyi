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
import com.supcon.ots.develop.domain.bo.ProjectImprovementListBo;
import com.supcon.ots.develop.domain.vo.ProjectImprovementListVo;
import com.supcon.ots.develop.service.IProjectImprovementListService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目改善清单
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/projectImprovementList")
public class ProjectImprovementListController extends BaseController {

    private final IProjectImprovementListService projectImprovementListService;

    /**
     * 查询项目改善清单列表
     * @param projectId 项目Id
     */
    @SaCheckPermission("develop:projectImprovementList:list")
    @GetMapping("/list/{projectId}")
    public TableDataInfo<ProjectImprovementListVo> list(@PathVariable Long projectId, PageQuery pageQuery) {
        return projectImprovementListService.queryPageList(projectId, pageQuery);
    }


    /**
     * 获取项目改善清单详细信息
     *
     * @param projectImprovementId 主键
     */
    @SaCheckPermission("develop:projectImprovementList:query")
    @GetMapping("/{projectImprovementId}")
    public R<ProjectImprovementListVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long projectImprovementId) {
        return R.ok(projectImprovementListService.queryById(projectImprovementId));
    }

    /**
     * 新增项目改善清单
     */
    @SaCheckPermission("develop:projectImprovementList:add")
    @Log(title = "项目改善清单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ProjectImprovementListBo bo) {
        return toAjax(projectImprovementListService.insertByBo(bo));
    }

    /**
     * 修改项目改善清单
     */
    @SaCheckPermission("develop:projectImprovementList:edit")
    @Log(title = "项目改善清单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ProjectImprovementListBo bo) {
        return toAjax(projectImprovementListService.updateByBo(bo));
    }

    /**
     * 删除项目改善清单
     *
     * @param projectImprovementIds 主键串
     */
    @SaCheckPermission("develop:projectImprovementList:remove")
    @Log(title = "项目改善清单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{projectImprovementIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] projectImprovementIds) {
        return toAjax(projectImprovementListService.deleteWithValidByIds(List.of(projectImprovementIds), true));
    }
}
