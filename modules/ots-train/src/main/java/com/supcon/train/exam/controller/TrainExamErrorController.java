package com.supcon.train.exam.controller;
import com.supcon.common.core.domain.R;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.exam.domain.bo.TrainExamErrorBo;
import com.supcon.train.exam.domain.vo.TrainExamErrorVo;
import com.supcon.train.exam.service.ITrainExamErrorService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
* 考试异常管理
*/
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/exam/error")
public class TrainExamErrorController extends BaseController {

    private final ITrainExamErrorService trainExamErrorService;

    @GetMapping (value = "/list")
    public TableDataInfo<TrainExamErrorVo> list(TrainExamErrorBo bo, PageQuery pageQuery) {
        return trainExamErrorService.list(bo,pageQuery);
    }
    @Log(title = "考试异常", businessType = BusinessType.INSERT)
    @PostMapping (value = "/add")
    public R<Void> add(@RequestBody TrainExamErrorBo bo) {
        return toAjax(trainExamErrorService.add(bo));
    }
    @Log(title = "异常恢复", businessType = BusinessType.INSERT)
    @PostMapping (value = "/release")
    public R<Void> release(TrainExamErrorBo bo) {
        return toAjax(trainExamErrorService.release(bo));
    }
}
