package com.supcon.train.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.course.service.ICourseCommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课程评价
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/course")
public class CourseCommentController extends BaseController {

    private final ICourseCommentService courseCommentService;

    /**
     * 新增课程评价
     */
    @SaCheckPermission("train:courseComment:add")
    @Log(title = "课程评价", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addCourseComment")
    public R<Long> addCourseComment(@Validated(AddGroup.class) @RequestBody JSONObject jsonObject) {
        return R.ok(courseCommentService.addCourseComment(jsonObject));
    }

    /**
     * 查询个人课程评价
     * @param courseId 课程id
     */
    @SaCheckPermission("train:courseComment:query")
    @PostMapping(value = "/queryCourseComment")
    public R<JSONObject> queryCourseComment(Long courseId) {
        return R.ok(courseCommentService.queryCourseComment(courseId));
    }

    /**
     * 查询课程评价综合数据
     * @param courseId 课程id
     */
    @SaCheckPermission("train:courseComment:queryCourseCommentRate")
    @PostMapping(value = "/queryCourseCommentRate")
    public R<JSONObject> queryCourseCommentRate(Long courseId) {
        return R.ok(courseCommentService.queryCourseCommentRate(courseId));
    }

    /**
     * 修改课程评价
     */
    @SaCheckPermission("train:courseComment:update")
    @Log(title = "课程评价", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping(value = "/updateCourseComment")
    public R<Void> updateCourseComment(@Validated(EditGroup.class) @RequestBody JSONObject jsonObject) {
        return toAjax(courseCommentService.updateCourseComment(jsonObject));
    }

    /**
     * 删除课程评价
     */
    @SaCheckPermission("train:courseComment:delete")
    @Log(title = "课程评价", businessType = BusinessType.DELETE)
    @RepeatSubmit()
    @PutMapping(value = "/deleteCourseComment")
    public R<Void> deleteCourseComment(@RequestBody JSONObject jsonObject) {
        return toAjax(courseCommentService.deleteCourseComment(jsonObject));
    }
}
