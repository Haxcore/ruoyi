package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.CourseInspectionModifyBo;
import com.supcon.ots.develop.domain.bo.CourseInspectionSearchBo;
import com.supcon.ots.develop.domain.vo.CourseInspectionVo;
import com.supcon.ots.develop.service.ICourseInspectionService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 课程巡查
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/courseInspection")
public class CourseInspectionController extends BaseController {

    private final ICourseInspectionService courseInspectionService;

    /**
     * 查询课程巡查列表
     */
    @SaCheckPermission("develop:courseInspection:list")
    @GetMapping("/list")
    public TableDataInfo<CourseInspectionVo> list(CourseInspectionSearchBo bo, PageQuery pageQuery) {
        return courseInspectionService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取课程巡查详细信息
     *
     * @param courseInspectionId 主键
     */
    @SaCheckPermission("develop:courseInspection:query")
    @GetMapping("/{courseInspectionId}")
    public R<CourseInspectionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long courseInspectionId) {
        return R.ok(courseInspectionService.queryById(courseInspectionId));
    }

    /**
     * 修改课程巡查
     */
    @SaCheckPermission("develop:courseInspection:edit")
    @Log(title = "课程巡查", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated @RequestBody CourseInspectionModifyBo bo) {
        return toAjax(courseInspectionService.updateByBo(bo));
    }
}
