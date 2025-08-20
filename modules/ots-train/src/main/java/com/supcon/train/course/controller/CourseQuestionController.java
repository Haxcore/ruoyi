package com.supcon.train.course.controller;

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
import com.supcon.train.course.domain.bo.CourseQuestionAnswerBo;
import com.supcon.train.course.domain.bo.CourseQuestionBo;
import com.supcon.train.course.domain.vo.CourseQuestionVo;
import com.supcon.train.course.service.ICourseQuestionService;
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
 * 课程问答
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/course")
public class CourseQuestionController extends BaseController {

    private final ICourseQuestionService courseQuestionService;

    /**
     * 新增课程问答
     */
    @SaCheckPermission("train:courseQuestion:add")
    @Log(title = "课程问答", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addCourseQuestion")
    public R<Void> addCourseQuestion(@Validated(AddGroup.class) @RequestBody CourseQuestionBo courseQuestionBo) {
        return toAjax(courseQuestionService.addCourseQuestion(courseQuestionBo));
    }

    /**
     * 修改课程问答
     */
    @SaCheckPermission("train:courseQuestion:update")
    @Log(title = "课程问答", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping(value = "/updateCourseQuestion")
    public R<Void> updateCourseQuestion(@Validated(EditGroup.class) @RequestBody CourseQuestionBo courseQuestionBo) {
        return toAjax(courseQuestionService.updateCourseQuestion(courseQuestionBo));
    }

    /**
     * 开放/关闭课程问答
     * @param id 课程问答id
     * @param state 状态
     */
    @SaCheckPermission("train:courseQuestion:openOrClose")
    @Log(title = "课程问答", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping(value = "/openOrClose")
    public R<Void> openOrClose(String id, String state) {
        return toAjax(courseQuestionService.openOrClose(id, state));
    }

    /**
     * 新增课程问答回答
     */
    @SaCheckPermission("train:courseQuestion:addAnswer")
    @Log(title = "课程问答回答", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addCourseQuestionAnswer")
    public R<Void> addCourseQuestionAnswer(@Validated(AddGroup.class) @RequestBody
                                               CourseQuestionAnswerBo courseQuestionAnswerBo) {
        return toAjax(courseQuestionService.addCourseQuestionAnswer(courseQuestionAnswerBo));
    }

    /**
     * 修改课程问答回答
     */
    @SaCheckPermission("train:courseQuestion:updateAnswer")
    @Log(title = "课程问答回答", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping(value = "/updateCourseQuestionAnswer")
    public R<Void> updateCourseQuestionAnswer(@Validated(EditGroup.class) @RequestBody
                                                  CourseQuestionAnswerBo courseQuestionAnswerBo) {
        return toAjax(courseQuestionService.updateCourseQuestionAnswer(courseQuestionAnswerBo));
    }

    /**
     * 查询课程问答及回答
     * @param courseId 课程id
     * @param taskId 课程任务id
     * @param content 问题内容
     * @param pageQuery 分页
     */
    @SaCheckPermission("train:courseQuestion:list")
    @GetMapping("/selectCourseQuestionList")
    public TableDataInfo<CourseQuestionVo> selectCourseQuestionList(@NotNull(message = "课程id不能为空") Long courseId,
                                                                    Long taskId, String content,
                                                                    PageQuery pageQuery) {
        return courseQuestionService.selectCourseQuestionList(courseId, taskId, content, pageQuery);
    }

    /**
     * 删除课程问答回答
     * @param answerId 回答id
     */
    @SaCheckPermission("train:courseQuestion:deleteAnswer")
    @Log(title = "课程问答回答", businessType = BusinessType.DELETE)
    @RepeatSubmit()
    @PutMapping(value = "/deleteCourseQuestionAnswerById")
    public R<Void> deleteCourseQuestionAnswerById(@NotNull(message = "回答id不能为空") Long answerId) {
        return toAjax(courseQuestionService.deleteCourseQuestionAnswerById(answerId));
    }
}
