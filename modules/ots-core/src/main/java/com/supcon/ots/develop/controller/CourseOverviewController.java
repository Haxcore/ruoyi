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
import com.supcon.ots.develop.domain.bo.CourseOverviewBo;
import com.supcon.ots.develop.domain.vo.CourseOverviewVo;
import com.supcon.ots.develop.service.ICourseOverviewService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目概述
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/courseOverview")
public class CourseOverviewController extends BaseController {

    private final ICourseOverviewService courseOverviewService;

    /**
     * 查询项目概述列表
     */
    @SaCheckPermission("develop:courseOverview:list")
    @GetMapping("/list/{projectId}")
    public TableDataInfo<CourseOverviewVo> list(@PathVariable Long projectId, PageQuery pageQuery) {
        return courseOverviewService.queryPageList(projectId, pageQuery);
    }

    /**
     * 获取项目概述详细信息
     *
     * @param courseId 主键
     */
    @SaCheckPermission("develop:courseOverview:query")
    @GetMapping("/{courseId}")
    public R<CourseOverviewVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long courseId) {
        return R.ok(courseOverviewService.queryById(courseId));
    }

    /**
     * 新增项目概述
     */
    @SaCheckPermission("develop:courseOverview:add")
    @Log(title = "项目概述", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CourseOverviewBo bo) {
        return toAjax(courseOverviewService.insertByBo(bo));
    }

    /**
     * 修改项目概述
     */
    @SaCheckPermission("develop:courseOverview:edit")
    @Log(title = "项目概述", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CourseOverviewBo bo) {
        return toAjax(courseOverviewService.updateByBo(bo));
    }

    /**
     * 删除项目概述
     *
     * @param courseIds 主键串
     */
    @SaCheckPermission("develop:courseOverview:remove")
    @Log(title = "项目概述", businessType = BusinessType.DELETE)
    @DeleteMapping("/{courseIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] courseIds) {
        return toAjax(courseOverviewService.deleteWithValidByIds(List.of(courseIds), true));
    }
}
