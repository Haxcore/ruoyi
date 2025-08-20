package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireAddBo;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireEditBo;
import com.supcon.ots.develop.domain.vo.CourseQuestionnaireVo;
import com.supcon.ots.develop.service.ICourseQuestionnaireService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 课程问卷
 *
 * @author ZhangWeiDong
 * @date 2024-09-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/courseQuestionnaire")
public class CourseQuestionnaireController extends BaseController {

    private final ICourseQuestionnaireService courseQuestionnaireService;

    /**
     * 查询项目课程问卷列表
     * @param projectId 项目Id
     */
    @SaCheckPermission("develop:courseQuestionnaire:list")
    @GetMapping("/list/{projectId}")
    public R<List<CourseQuestionnaireVo>> list(@PathVariable Long projectId) {
        return R.ok(courseQuestionnaireService.queryListByPjId(projectId));
    }

    /**
     * 新增课程问卷
     * @param bo 新增对象
     */
    @SaCheckPermission("develop:courseQuestionnaire:add")
    @Log(title = "课程问卷", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody CourseQuestionnaireAddBo bo) {
        return toAjax(courseQuestionnaireService.insertByBo(bo));
    }

    /**
     * 获取课程问卷详细信息
     * @param questionnaireId 问卷Id
     */
    @SaIgnore
    @SaCheckPermission("develop:courseQuestionnaire:query")
    @GetMapping("/{questionnaireId}")
    public R<CourseQuestionnaireVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long questionnaireId) {
        return R.ok(courseQuestionnaireService.queryById(questionnaireId));
    }

    /**
     * 修改课程问卷
     * @param bo 问卷修改对象
     */
    @SaCheckPermission("develop:courseQuestionnaire:edit")
    @Log(title = "课程问卷", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated @RequestBody CourseQuestionnaireEditBo bo) {
        return toAjax(courseQuestionnaireService.updateByBo(bo));
    }

    /**
     * 删除课程问卷
     * @param questionnaireIds 主键串
     */
    @SaCheckPermission("develop:courseQuestionnaire:remove")
    @Log(title = "课程问卷", businessType = BusinessType.DELETE)
    @DeleteMapping("/{questionnaireIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] questionnaireIds) {
        return toAjax(courseQuestionnaireService.deleteWithValidByIds(List.of(questionnaireIds)));
    }


    /**
     * 获取问卷统计信息
     * @param projectId 项目id
     * @return 统计数据
     */
    @GetMapping("/courseContentStatistics/{projectId}")
    @SaCheckPermission("develop:courseQuestionnaire:courseContentStatistics")
    public R<Map<String, List<?>>> getCourseQuestionnaireStatistics(@PathVariable Long projectId) {
        return R.ok(courseQuestionnaireService.getCourseContentStatistics(projectId));
    }

    /**
     * 获取雷达图统计信息
     * @param projectId 项目id
     * @return
     */
    @GetMapping("/radarChartStatistics/{projectId}")
    @SaCheckPermission("develop:courseQuestionnaire:radarChartStatistics")
    public R<Map<String, Object>> getRadarChartStatistics(@PathVariable Long projectId) {
        return R.ok(courseQuestionnaireService.getRadarChartStatistics(projectId));
    }
}
