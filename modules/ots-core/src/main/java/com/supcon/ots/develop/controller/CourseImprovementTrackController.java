package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.CourseImprovementTrackAddBo;
import com.supcon.ots.develop.domain.bo.CourseImprovementTrackUpdateBo;
import com.supcon.ots.develop.domain.vo.CourseImprovementTrackVo;
import com.supcon.ots.develop.service.ICourseImprovementTrackService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 课程改进跟踪
 *
 * @author ZhangWeiDong
 * @date 2024-10-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/courseImprovementTrack")
public class CourseImprovementTrackController extends BaseController {

    private final ICourseImprovementTrackService courseImprovementTrackService;

    /**
     * 查询课程改进跟踪列表
     */
    @SaCheckPermission("develop:courseImprovementTrack:list")
    @GetMapping("/list/{projectId}")
    public TableDataInfo<CourseImprovementTrackVo> list(@NotNull(message = "项目id不能为空") @PathVariable Long projectId,
                                                        PageQuery pageQuery) {
        return courseImprovementTrackService.queryPageList(projectId, pageQuery);
    }

    /**
     * 获取课程改进跟踪详细信息
     *
     * @param improvementTrackId 主键
     */
    @SaCheckPermission("develop:courseImprovementTrack:query")
    @GetMapping("/{improvementTrackId}")
    public R<CourseImprovementTrackVo> getInfo(@NotNull(message = "主键不能为空")
                                                @PathVariable Long improvementTrackId) {
        return R.ok(courseImprovementTrackService.queryById(improvementTrackId));
    }

    /**
     * 新增课程改进跟踪
     */
    @SaCheckPermission("develop:courseImprovementTrack:add")
    @Log(title = "课程改进跟踪", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody CourseImprovementTrackAddBo bo) {
        return toAjax(courseImprovementTrackService.insertByBo(bo));
    }

    /**
     * 修改课程改进跟踪
     */
    @SaCheckPermission("develop:courseImprovementTrack:edit")
    @Log(title = "课程改进跟踪", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated @RequestBody CourseImprovementTrackUpdateBo bo) {
        return toAjax(courseImprovementTrackService.updateByBo(bo));
    }

    /**
     * 删除课程改进跟踪
     *
     * @param improvementTrackIds 主键串
     */
    @SaCheckPermission("develop:courseImprovementTrack:remove")
    @Log(title = "课程改进跟踪", businessType = BusinessType.DELETE)
    @DeleteMapping("/{improvementTrackIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] improvementTrackIds) {
        return toAjax(courseImprovementTrackService.deleteWithValidByIds(List.of(improvementTrackIds), true));
    }
}
