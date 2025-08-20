package com.supcon.train.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.course.domain.bo.CourseBo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import com.supcon.train.course.domain.vo.CourseVo;
import com.supcon.train.course.service.ICourseService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 课程
 *
 * @author lijiaxin
 * @date 2025-02-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/course")
public class CourseController extends BaseController {

    private final ICourseService courseService;

    /**
     * 新增课程
     */
    @SaCheckPermission("train:course:add")
    @Log(title = "课程", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addCourse")
    public R<Long> addCourse(@Validated(AddGroup.class) @RequestBody CourseBo courseBo) {
        return R.ok(courseService.addCourse(courseBo));
    }

    /**
     * 批量删除课程
     * @param ids 课程id数组
     */
    @SaCheckPermission("train:course:delete")
    @Log(title = "课程", businessType = BusinessType.DELETE)
    @RepeatSubmit()
    @DeleteMapping(value = "/deleteCourseByIds")
    public R<Void> deleteCourseByIds(@NotEmpty(message = "主键不能为空") Long[] ids) {
        return toAjax(courseService.deleteCourseByIds(List.of(ids)));
    }

    /**
     * 更新课程
     */
    @SaCheckPermission("train:course:update")
    @Log(title = "课程", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping(value = "/updateCourse")
    public R<Void> updateCourse(@Validated(EditGroup.class) @RequestBody CourseBo courseBo) {
        return toAjax(courseService.updateCourse(courseBo));
    }

    /**
     * 根据id查询课程
     * @param id id
     */
    @SaCheckPermission("train:course:query")
    @GetMapping(value = "/selectCourseById")
    public R<CourseVo> selectCourseById(@NotNull(message = "id不能为空") Long id) {
        return R.ok(courseService.selectCourseById(id));
    }

    /**
     * 按条件查询课程
     */
    @SaCheckPermission("train:course:list")
    @GetMapping(value = "/selectCourse")
    public TableDataInfo<CourseVo> selectCourse(CourseBo courseBo, PageQuery pageQuery) {
        return courseService.selectCourse(courseBo, pageQuery);
    }

    /**
     * 发布/停止
     * @param state 状态
     * @param courseId 课程id
     */
    @SaCheckPermission("train:course:publishOrStop")
    @Log(title = "课程", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping(value = "/publishOrStop")
    public R<Void> publishOrStop(String state, String courseId) {
        return toAjax(courseService.publishOrStop(state, courseId));
    }

    /**
     * 查询我的课程
     * @param name 课程名称
     * @param pageQuery 分页
     */
    @SaCheckPermission("train:course:selectMyCourse")
    @PostMapping(value = "/selectMyCourse")
    public TableDataInfo<CourseVo> selectMyCourse(String name, PageQuery pageQuery) {
        return courseService.selectMyCourse(name, pageQuery);
    }

    /**
     * 查询课程概述
     * @param courseId 课程id
     */
    @SaCheckPermission("train:course:getCourseGeneral")
    @GetMapping(value = "/getCourseGeneral")
    public R<JSONObject> getCourseGeneral(@NotNull(message = "课程id不能为空") Long courseId) {
        return R.ok(courseService.getCourseGeneral(courseId));
    }

    /**
     * 学员统计概况
     * @param courseId 课程id
     * @param name 学员名称
     * @param pageQuery 分页
     */
    @SaCheckPermission("train:course:getStudentStatistic")
    @GetMapping(value = "/getStudentStatistic")
    public TableDataInfo<Map<String, Object>> getStudentStatistic(Long courseId, String name, PageQuery pageQuery) {
        return courseService.getStudentStatistic(courseId, name, pageQuery);
    }

    /**
     * 任务统计概况
     * @param courseId 课程id
     * @param name 任务名称
     * @param pageQuery 分页
     */
    @SaCheckPermission("train:course:getTaskStatistic")
    @GetMapping(value = "/getTaskStatistic")
    public TableDataInfo<CourseTaskVo> getTaskStatistic(Long courseId, String name, PageQuery pageQuery) {
        return courseService.getTaskStatistic(courseId, name, pageQuery);
    }
}
