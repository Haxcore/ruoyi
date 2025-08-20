package com.supcon.train.course.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.course.domain.bo.CourseMemberBo;
import com.supcon.train.course.domain.vo.CourseMemberVo;
import com.supcon.train.course.service.ICourseMemberService;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 课程成员
 *
 * @author lijiaxin
 * @date 2025-02-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/course")
public class CourseMemberController extends BaseController {

    private final ICourseMemberService courseMemberService;

    /**
     * 批量添加课程成员
     */
    @SaCheckPermission("train:courseMember:add")
    @Log(title = "课程成员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addCourseMember")
    public R<Void> addCourseMember(@Validated(AddGroup.class) @RequestBody CourseMemberBo courseMemberBo) {
        return toAjax(courseMemberService.addCourseMember(courseMemberBo));
    }

    /**
     * 删除课程成员
     * @param courseMemberIds 主键串
     */
    @SaCheckPermission("train:courseMember:delete")
    @Log(title = "课程成员", businessType = BusinessType.DELETE)
    @DeleteMapping(value = "/deleteCourseMemberByIds")
    public R<Void> deleteCourseMemberByIds(@NotEmpty(message = "主键不能为空") Long[] courseMemberIds) {
        return toAjax(courseMemberService.deleteCourseMemberByIds(List.of(courseMemberIds)));
    }

    /**
     * 查询课程成员
     * @param courseId 课程id
     * @param name 人员名称
     */
    @SaCheckPermission("train:courseMember:list")
    @GetMapping(value = "/selectCourseMemberList")
    public TableDataInfo<CourseMemberVo> selectCourseMemberList(Long courseId, String name, PageQuery pageQuery) {
        return courseMemberService.selectCourseMemberList(courseId, name, pageQuery);
    }
}
