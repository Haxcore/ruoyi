package com.supcon.ots.develop.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.web.core.BaseController;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.excel.utils.ExcelUtil;
import com.supcon.ots.develop.domain.vo.QuestionsVo;
import com.supcon.ots.develop.domain.bo.QuestionsBo;
import com.supcon.ots.develop.service.IQuestionsService;
import com.supcon.common.mybatis.core.page.TableDataInfo;

/**
 * 问卷问题
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/questions")
public class QuestionsController extends BaseController {

    private final IQuestionsService questionsService;

    /**
     * 查询问卷问题列表
     */
    @SaCheckPermission("develop:questions:list")
    @GetMapping("/list")
    public TableDataInfo<QuestionsVo> list(QuestionsBo bo, PageQuery pageQuery) {
        return questionsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出问卷问题列表
     */
    @SaCheckPermission("develop:questions:export")
    @Log(title = "问卷问题", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(QuestionsBo bo, HttpServletResponse response) {
        List<QuestionsVo> list = questionsService.queryList(bo);
        ExcelUtil.exportExcel(list, "问卷问题", QuestionsVo.class, response);
    }

    /**
     * 获取问卷问题详细信息
     *
     * @param questionId 主键
     */
    @SaCheckPermission("develop:questions:query")
    @GetMapping("/{questionId}")
    public R<QuestionsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long questionId) {
        return R.ok(questionsService.queryById(questionId));
    }

    /**
     * 新增问卷问题
     */
    @SaCheckPermission("develop:questions:add")
    @Log(title = "问卷问题", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody QuestionsBo bo) {
        return toAjax(questionsService.insertByBo(bo));
    }

    /**
     * 修改问卷问题
     */
    @SaCheckPermission("develop:questions:edit")
    @Log(title = "问卷问题", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody QuestionsBo bo) {
        return toAjax(questionsService.updateByBo(bo));
    }

    /**
     * 删除问卷问题
     *
     * @param questionIds 主键串
     */
    @SaCheckPermission("develop:questions:remove")
    @Log(title = "问卷问题", businessType = BusinessType.DELETE)
    @DeleteMapping("/{questionIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] questionIds) {
        return toAjax(questionsService.deleteWithValidByIds(List.of(questionIds), true));
    }
}
