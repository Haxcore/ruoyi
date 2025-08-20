package com.supcon.train.exam.controller;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.supcon.common.core.domain.R;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.exam.domain.bo.TrainExamBo;
import com.supcon.train.exam.domain.bo.TrainPaperBo;
import com.supcon.train.exam.domain.vo.TrainExamVo;
import com.supcon.train.exam.service.ITrainExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

/**
* 考试表控制层
*
*/
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/exam")
public class TrainExamController extends BaseController {
    /**
     * 服务对象
     */
    private final ITrainExamService ITrainExamService;
    /**
     * 查询考试列表
     */
    @SaCheckPermission("train:exam:list")
    @GetMapping("list")
    public TableDataInfo<TrainExamVo> list(TrainExamBo bo, PageQuery pageQuery) {

        return ITrainExamService.queryPageList(bo,pageQuery);
    }
    @SaCheckPermission("train:exam:add")
    @Log(title = "新增考试", businessType = BusinessType.INSERT)
    @PostMapping("add")
    public R<TrainExamBo> add(@RequestBody TrainExamBo bo) {
        return R.ok(ITrainExamService.add(bo));
    }
    @Log(title = "新增批阅人", businessType = BusinessType.INSERT)
    @PostMapping("saveReviews")
    public R<Void> saveReviews(@RequestBody TrainExamBo bo) {
        return toAjax(ITrainExamService.saveReviews(bo));
    }

    /**
     * 更新考试
     */
    @Log(title = "更新试卷", businessType = BusinessType.UPDATE)
    @PostMapping("update")
    public R<Void> update(@RequestBody TrainPaperBo bo) {
        return null;
    }
    /**
     * 删除考试
     */
    @SaCheckPermission("train:exam:del")
    @Log(title = "删除考试", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove/{ids}")
    public R<Void> remove(@PathVariable Long[] ids) {
        return toAjax(ITrainExamService.remove(Arrays.asList(ids)));
    }
    /**
     * 获取考试详情
     */
    @GetMapping(value = {"/", "/{eid}"})
    public R<TrainExamVo> getInfo(@PathVariable(value = "eid", required = false) Long eid) {
        return R.ok(ITrainExamService.getExamByPrimary(eid));
    }

    @Log(title = "添加考试试卷", businessType = BusinessType.INSERT)
    @PostMapping("addPaper2Exam")
    public R<Void> addPaper2Exam(@RequestParam long eid,@RequestParam long pid,@RequestParam(required = false) Long oid) {
        return toAjax(ITrainExamService.addPaper2Exam(eid,pid,oid));
    }
    /**
     * 查询我的考试
     */
    @SaCheckPermission("train:exam:selectMyExam")
    @PostMapping (value = "/selectMyExam")
    public R<List<TrainExamVo>> selectMyExam(@RequestBody  TrainExamBo bo) {
        return R.ok(ITrainExamService.selectMyExam(bo));
    }
    /**
     * 发布考试
     */
    @SaCheckPermission("train:exam:publish")
    @Log(title = "发布考试", businessType = BusinessType.UPDATE)
    @PostMapping (value = "/publish")
    public R<Void> publish(@RequestBody  TrainExamBo bo) {
        if(bo.getPublishState()&&!ITrainExamService.checkExamPaper(bo)){
            return R.fail("考试未配置试卷，无法发布");
        }
        return toAjax(ITrainExamService.publish(bo));
    }
    @SaCheckPermission("train:exam:copy")
    @Log(title = "复制考试", businessType = BusinessType.UPDATE)
    @PostMapping (value = "/copy")
    public R<Void> copy(@RequestBody  TrainExamBo bo) {
        return toAjax(ITrainExamService.copy(bo));
    }
    /**
     * 获取考试概况
     */
    @SaCheckPermission("train:exam:statistic")
    @PostMapping (value = "/statistic")
    public R<JSONObject> statistic(@RequestBody  TrainExamBo bo) {
        return R.ok(ITrainExamService.statistic(bo));
    }
    @GetMapping (value = "/validStart")
    public R<Void> validStart(TrainExamBo bo) {
        if(!ITrainExamService.fixedTimeCheck(bo)){
            return R.fail("超过补考次数");
        }
        if(!ITrainExamService.checkExamTime(bo)){
            return R.fail("考试未开始或已结束");
        }
        return R.ok();
    }
}
