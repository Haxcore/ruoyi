package com.supcon.train.exam.controller;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.excel.utils.ExcelUtil;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.exam.domain.bo.TrainExamReportBo;
import com.supcon.train.exam.domain.vo.TrainExamReportExportVo;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;
import com.supcon.train.exam.service.ITrainExamReportService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
* 考试报告控制层
*/
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/exam/report")
public class TrainExamReportController extends BaseController {
    /**
     * 服务对象
     */
    private final ITrainExamReportService trainExamReportService;

    /**
     * 考试提交
     * @param bo 业务对象
     * @return 返回报告id
     */
    @Log(title = "提交考试", businessType = BusinessType.INSERT)
    @PostMapping (value = "/submit")
    public  R<Long> submit(@RequestBody TrainExamReportBo bo) {
        return R.ok(trainExamReportService.submit(bo));
    }

    /**
     * 提交试卷批阅（讲师批阅）
     * @param bo 业务对象
     * @return response
     */
    @SaCheckPermission("train:report:review")
    @Log(title = "提交批阅", businessType = BusinessType.UPDATE)
    @PostMapping (value = "/review")
    public  R<String> review(@RequestBody TrainExamReportBo bo) {
        return trainExamReportService.review(bo);
    }

    /**
     * 查询考试报告列表（考试批阅、成绩排行）
     * @param bo 业务对象
     * @param pageQuery 分页对象
     * @return 报告分页
     */
    @SaCheckPermission("train:report:list")
    @GetMapping (value = "/list")
    public TableDataInfo<TrainExamReportVo> list(TrainExamReportBo bo, PageQuery pageQuery) {
        return trainExamReportService.list(bo,pageQuery);
    }

    /**
     * 查询考试报告详情（包含题目）
     * @param rid 报告id
     * @return 报告详情
     */
    @SaCheckPermission("train:report:info")
    @GetMapping(value = {"/", "/{rid}"})
    public R<TrainExamReportVo> getInfo(@PathVariable(value = "rid", required = false) Long rid) {
        return trainExamReportService.getInfo(rid);
    }
    /**
     * 缓存成员试卷答案
     */
    @PostMapping (value = "/saveTempAnswer")
    public void saveTempAnswer(@RequestBody TrainExamReportBo bo) {
        trainExamReportService.saveTempAnswer(bo);
    }
    @SaCheckPermission("train:report:rank")
    @GetMapping (value = "/rank")
    public TableDataInfo<TrainExamReportVo> rank(TrainExamReportBo bo, PageQuery pageQuery) {
        return trainExamReportService.rank(bo,pageQuery);
    }
    @SaCheckPermission("train:report:export")
    @Log(title = "导出成绩", businessType = BusinessType.EXPORT)
    @PostMapping("export")
    public void export(@RequestBody TrainExamReportBo bo,HttpServletResponse response) {
        TableDataInfo<TrainExamReportVo> selectRankVo = trainExamReportService.rank(bo,new PageQuery());
        //由于继承类baseEntity存在map属性，无法导出
        List<TrainExamReportExportVo> exportData = new ArrayList<>();
        if(selectRankVo.getRows()!=null&& !selectRankVo.getRows().isEmpty()){
            exportData = selectRankVo.getRows().stream()
                .map(vo -> {
                    TrainExamReportExportVo exportVo = new TrainExamReportExportVo();
                    exportVo.setUserId(vo.getUserId());
                    exportVo.setUserName(vo.getUserName());
                    exportVo.setAllScore(vo.getAllScore());
                    exportVo.setAllGetScore(vo.getAllGetScore());
                    exportVo.setStartTime(vo.getStartTime());
                    exportVo.setEndTime(vo.getEndTime());
                    exportVo.setPassState(vo.getPassState());
                    exportVo.setDeptName(vo.getDeptName());
                    return exportVo;
                })
                .toList();
        }
        ExcelUtil.exportExcel(exportData, "成绩排行", TrainExamReportExportVo.class, response);
    }
}
