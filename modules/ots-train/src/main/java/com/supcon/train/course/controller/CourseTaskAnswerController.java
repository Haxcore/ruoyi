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
import com.supcon.train.course.domain.bo.CourseTaskAnswerBo;
import com.supcon.train.course.domain.vo.CourseTaskAnswerVo;
import com.supcon.train.course.service.ICourseTaskAnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课程任务记录
 *
 * @author lijiaxin
 * @date 2025-02-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/course")
public class CourseTaskAnswerController extends BaseController {

    private final ICourseTaskAnswerService courseTaskAnswerService;

    /**
     * 新增课程任务记录
     */
    @SaCheckPermission("train:courseTaskAnswer:add")
    @Log(title = "课程任务记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addCourseTaskAnswer")
    public R<Void> addCourseTaskAnswer(@Validated(AddGroup.class) @RequestBody CourseTaskAnswerBo courseTaskAnswerBo) {
        return toAjax(courseTaskAnswerService.addCourseTaskAnswer(courseTaskAnswerBo));
    }

    /**
     * 查询课程任务记录
     * @param courseId 课程id
     * @param taskId 课程任务id
     * @param pageQuery 分页参数
     */
    @SaCheckPermission("train:courseTaskAnswer:list")
    @PostMapping(value = "/selectCourseTaskAnswer")
    public TableDataInfo<CourseTaskAnswerVo> selectCourseTaskAnswer(Long courseId, Long taskId, PageQuery pageQuery) {
        return courseTaskAnswerService.selectCourseTaskAnswer(courseId, taskId, pageQuery);
    }
}
