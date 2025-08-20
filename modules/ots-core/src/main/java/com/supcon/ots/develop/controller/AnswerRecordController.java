package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.AnswerRecordAddBo;
import com.supcon.ots.develop.service.IAnswerRecordService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 问卷记录
 *
 * @author ZhangWeiDong
 * @date 2024-09-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/answerRecord")
public class AnswerRecordController extends BaseController {

    private final IAnswerRecordService answerRecordService;

    /**
     * 新增问卷记录
     */
    @SaIgnore
//    @SaCheckPermission("develop:answerRecord:add")
    @Log(title = "问卷记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Valid @RequestBody @NotEmpty(message = "答题记录不能为空") List<AnswerRecordAddBo> bos) {
        return toAjax(answerRecordService.insertByBo(bos));
    }
}
