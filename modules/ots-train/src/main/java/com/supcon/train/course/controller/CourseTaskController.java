package com.supcon.train.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONArray;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.course.domain.bo.CourseTaskBo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import com.supcon.train.course.service.ICourseTaskService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课程任务
 *
 * @author lijiaxin
 * @date 2025-02-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/course")
public class CourseTaskController extends BaseController {

    private final ICourseTaskService courseTaskService;

    /**
     * 新增课程任务
     */
    @SaCheckPermission("train:courseTask:add")
    @Log(title = "课程任务", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addCourseTask")
    public R<Void> addCourseTask(@Validated(AddGroup.class) @RequestBody CourseTaskBo courseTaskBo) {
        return toAjax(courseTaskService.addCourseTask(courseTaskBo));
    }

    /**
     * 修改课程任务
     */
    @SaCheckPermission("train:courseTask:update")
    @Log(title = "课程任务", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping(value = "/updateCourseTask")
    public R<Void> updateCourseTask(@Validated(EditGroup.class) @RequestBody CourseTaskBo courseTaskBo) {
        return toAjax(courseTaskService.updateCourseTask(courseTaskBo));
    }

    /**
     * 删除课程任务
     * @param taskId 课程任务id
     */
    @SaCheckPermission("train:courseTask:delete")
    @Log(title = "课程任务", businessType = BusinessType.DELETE)
    @RepeatSubmit()
    @PutMapping(value = "/deleteCourseTaskById")
    public R<Void> deleteCourseTaskById(@NotNull(message = "课程任务id不能为空") Long taskId) {
        return toAjax(courseTaskService.deleteCourseTaskById(taskId));
    }

    /**
     * 查询课程任务
     */
    @SaCheckPermission("train:courseTask:list")
    @GetMapping(value = "/selectCourseTaskList")
    public TableDataInfo<CourseTaskVo> selectCourseTaskList(CourseTaskBo courseTaskBo, PageQuery pageQuery) {
        return courseTaskService.selectCourseTaskList(courseTaskBo, pageQuery);
    }

    /**
     * 查询课程任务详情
     * @param courseTaskId 课程任务id
     */
    @SaCheckPermission("train:courseTask:query")
    @GetMapping(value = "/selectCourseTaskById")
    public R<CourseTaskVo> selectCourseTaskById(@NotNull(message = "课程任务id不能为空") Long courseTaskId) {
        return R.ok(courseTaskService.selectCourseTaskById(courseTaskId));
    }

    /**
     * 查询学员课程任务
     * @param courseId 课程id
     */
    @SaCheckPermission("train:courseTask:selectMyCourseTaskList")
    @GetMapping(value = "/selectMyCourseTaskList")
    public R<JSONArray> selectMyCourseTaskList(Long courseId) {
        return R.ok(courseTaskService.selectMyCourseTaskList(courseId));
    }
}
