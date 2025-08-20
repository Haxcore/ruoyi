package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.StudentTranscriptBo;
import com.supcon.ots.develop.domain.vo.StudentTranscriptVo;
import com.supcon.ots.develop.service.IStudentTranscriptService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学员成绩单
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/studentTranscript")
public class StudentTranscriptController extends BaseController {

    private final IStudentTranscriptService studentTranscriptService;

    /**
     * 查询学员成绩单
     */
    @SaCheckPermission("develop:studentTranscript:list")
    @GetMapping("/{implementRecordId}")
    public R<List<StudentTranscriptVo>> list(@PathVariable Long implementRecordId) {
        return R.ok(studentTranscriptService.list(implementRecordId));
    }

    /**
     * 保存学员成绩
     */
    @SaCheckPermission("develop:studentTranscript:edit")
    @Log(title = "学员成绩单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Valid @RequestBody @NotEmpty(message = "保存数据不能为空") StudentTranscriptBo[] bos) {
        return toAjax(studentTranscriptService.updateByBo(bos));
    }

}
