package com.supcon.train.question.controller;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.excel.core.ExcelResult;
import com.supcon.common.excel.utils.ExcelUtil;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.vo.QuestionBaseImportVo;
import com.supcon.train.question.domain.vo.QuestionBaseInfoVo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.listener.QuestionImportListener;
import com.supcon.train.question.service.IQuestionBaseService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
* 试卷题目(ots_question_base)表控制层
*
* @author xxxxx
*/
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/question")
public class QuestionBaseController extends BaseController {
    /**
    * 服务对象
    */
    private final IQuestionBaseService IQuestionBaseService;

    /**
    * 查询题库列表
    */
    @SaCheckPermission("train:question:list")
    @GetMapping("list")
    public TableDataInfo<QuestionBaseVo> list(QuestionBaseBo bo,PageQuery pageQuery) {

        return IQuestionBaseService.queryPageList(bo,pageQuery);
    }
    @SaCheckPermission("train:question:add")
    @Log(title = "新增题目", businessType = BusinessType.INSERT)
    @PostMapping("add")
    @Transactional(rollbackFor = Exception.class)
    public R<Void> add(@RequestBody QuestionBaseBo bo) {
        return toAjax(IQuestionBaseService.addQuestion(bo));
    }
    @PostMapping("update")
    @Transactional(rollbackFor = Exception.class)
    public R<Void> update(@RequestBody QuestionBaseBo bo) {
        return toAjax(IQuestionBaseService.updateQuestion(bo));
    }
    /**
     * 删除题库
     */
    @SaCheckPermission("train:question:del")
    @Log(title = "删除题库", businessType = BusinessType.DELETE)
    @DeleteMapping
    @Transactional(rollbackFor = Exception.class)
    public R<Void> del(@RequestBody QuestionBaseBo bo) {
        return toAjax(IQuestionBaseService.delQuestion(bo));
    }
    @SaCheckPermission("train:question:deletes")
    @Log(title = "批量删除题库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @Transactional(rollbackFor = Exception.class)
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(IQuestionBaseService.delQuestion(Arrays.asList(ids)));
    }
    @SaCheckPermission("train:question:info")
    @GetMapping(value = {"/", "/{qid}"})
    public R<QuestionBaseInfoVo> getInfo(@PathVariable(value = "qid", required = false) Long qId) {
        QuestionBaseInfoVo qvo = new QuestionBaseInfoVo();

        QuestionBaseVo questionBase=IQuestionBaseService.queryQuestionByID(qId);

        qvo.setQuestionBase(questionBase);

        List<String> list=new ArrayList<>();

        qvo.setTags(list);

        return R.ok(qvo);
    }
    @GetMapping("/getAllQuestionByPaper")
    public List<QuestionBaseVo> getAllQuestionByPaper(@RequestBody QuestionBaseBo bo){

        return IQuestionBaseService.getAllQuestionByPaper(bo);
    }
    @SaCheckPermission("train:question:import")
    @Log(title = "题库导入", businessType = BusinessType.IMPORT)
    @PostMapping(value = "/importData", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<Void> importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<QuestionBaseImportVo> result = ExcelUtil.importExcel(file.getInputStream(), QuestionBaseImportVo.class, new QuestionImportListener());
        return R.ok(result.getAnalysis());
    }
    @SaCheckPermission("train:question:export")
    @Log(title = "题库导出", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(QuestionBaseBo bo, PageQuery pageQuery,HttpServletResponse response) {
        List<QuestionBaseVo> list = IQuestionBaseService.selectQuestion(bo,pageQuery);
        //list.forEach(x->{x.setOptions(null);x.setOpsMatches(null);});
        String head = "填写说明（本须知不可删除，否则会导致导入失败）：" +
            "\n <1>填写题目id，导入时则为修改，不填则为新增 " +
            "\n <2>答案通过逗号分隔" +
            "\n <3>题型：通过下拉菜单选择" +
            "\n <4>专业：通过下拉菜单选择" +
            "\n <5>填空题用“{{”和“}}”表示填空项，如：补全诗句：{{床前明月光}}，疑是地上霜。{{举头望明月}}，低头思故乡。";
        ExcelUtil.exportExcel(list, "题库数据", QuestionBaseVo.class, response,head);
    }
    @SaCheckPermission("train:question:template")
    @Log(title = "获取导入模板", businessType = BusinessType.OTHER)
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "题库数据", QuestionBaseVo.class, response);
    }
}
