package com.supcon.train.exam.controller;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.train.exam.domain.bo.TrainPaperBo;
import com.supcon.train.exam.domain.bo.TrainPaperQuestionBo;
import com.supcon.train.exam.domain.vo.TrainPaperVo;
import com.supcon.train.exam.service.IPaperService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.OutputStream;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
* 试卷库控制层
*/
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/paper")
public class TrainPaperController extends BaseController {
    /**
    * 服务对象
    */
    private final IPaperService paperService;
    /**
    * 查询试卷列表
    */
    @SaCheckPermission("train:paper:list")
    @GetMapping("list")
    public TableDataInfo<TrainPaperVo> list(TrainPaperBo bo, PageQuery pageQuery) {

        return paperService.queryPageList(bo,pageQuery);
    }
    @SaCheckPermission("train:paper:add")
    @Log(title = "新增试卷", businessType = BusinessType.INSERT)
    @PostMapping("add")
    public R<Long> add(@RequestBody TrainPaperBo bo) {
        return R.ok(paperService.add(bo));
    }
    /**
     * 更新试卷
     */
    @PostMapping("update")
    public R<Void> update(@RequestBody TrainPaperBo bo) {
        return null;
    }
    /**
     * 删除试卷
     */
    @SaCheckPermission("train:paper:del")
    @Log(title = "删除试卷", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(paperService.remove(Arrays.asList(ids)));
    }
    /**
     * 获取试卷详情
     */
    @SaCheckPermission("train:paper:info")
    @GetMapping(value = {"/", "/{qid}"})
    public R<TrainPaperVo> getInfo(@PathVariable(value = "qid", required = false) Long qId) {

       return R.ok(paperService.getPaperById(qId));
    }

    /**
     * 考试id
     * @param examId 考试id
     * @param pid 试卷id
     * @return 试卷详情
     */
    @SaCheckPermission("train:paper:generatePaper")
    @GetMapping(value = {"/generatePaper/{pid}/{examId}"})
    public R<TrainPaperVo> generatePaper(@PathVariable(value = "examId",required = false) Long examId,
                                         @PathVariable(value = "pid") Long pid) {
        if(!paperService.existPaper(pid)){
            return R.fail("当前试卷不存在、请联系系统管理员");
        }
        return R.ok(paperService.generatePaper(pid,examId));
    }
    @SaCheckPermission("train:paper:practice")
    @GetMapping(value = {"/generatePractice/{pid}"})
    public R<TrainPaperVo> generatePractice(@PathVariable(value = "pid") Long pid) {
        if(!paperService.existPaper(pid)){
            return R.fail("当前练习不存在、请联系系统管理员");
        }
        return R.ok(paperService.generatePractice(pid));
    }
    @Log(title = "保存随机试卷设置", businessType = BusinessType.INSERT)
    @PostMapping("savePaperSetting")
    public R<Boolean> savePaperSetting(@RequestBody TrainPaperBo bo) {
        return paperService.savePaperSetting(bo);
    }
    /**
     * 添加试卷题目
     */
    @SaCheckPermission("train:paper:addQ2P")
    @Log(title = "添加试卷题目", businessType = BusinessType.INSERT)
    @PostMapping("addQuestion2Paper")
    public R<Void> addQuestion2Paper(@RequestBody TrainPaperQuestionBo bo) {
        return toAjax(paperService.addQuestion2Paper(bo));
    }
    @SaCheckPermission("train:paper:delQ2P")
    @Log(title = "移除试卷题目", businessType = BusinessType.DELETE)
    @DeleteMapping("removeQuestionToPaper")
    public R<Void> removeQuestionToPaper(@RequestBody TrainPaperQuestionBo bo) {
        return toAjax(paperService.removeQuestionToPaper(bo));
    }
    @SaCheckPermission("train:paper:export")
    @Log(title = "导出试卷", businessType = BusinessType.EXPORT)
    @PostMapping("export")
    public void export(TrainPaperBo bo, HttpServletResponse response) throws IOException {

        TrainPaperVo paper=paperService.generatePaper(bo.getId(),null);
        // 准备要填充的数据，以 map 的形式
        Map<String, Object> data = new HashMap<>();
        data.put("name", paper.getName());
        //获取题目详情、答案详情
        data.put("questionMap",paper.getQuestions());

        Configuration configuration = new Configuration(Configuration.VERSION_2_3_31);

        configuration.setClassForTemplateLoading(this.getClass(), "/templates");

        try {
            Template template = configuration.getTemplate("试卷导出.ftl");

            StringWriter stringWriter = new StringWriter();

            template.process(data, stringWriter);

            // 创建 Word 文档
            try (XWPFDocument document = new XWPFDocument()) {
                // 解析生成的 HTML 内容
                String content = stringWriter.toString();
                Document doc = Jsoup.parse(content);

                // 将解析后的内容添加到 Word 文档中
                for (Element elem : doc.body().children()) {
                    XWPFParagraph paragraph = document.createParagraph();
                    paragraph.createRun().setText(elem.text()); // 获取纯文本
                }
                // 设置响应内容
                response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
                response.setHeader("Content-Disposition", "attachment; filename=\"exported_document.docx\"");

                // 将文档输出到响应流
                try (OutputStream out = response.getOutputStream()) {
                    document.write(out);
                    out.flush();
                }
            }
        } catch (IOException | TemplateException e) {
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "导出失败: " + e.getMessage());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        /*// 加载模板文件，确保此文件在项目的资源路径中
        try (XWPFTemplate template = XWPFTemplate.compile(Objects.requireNonNull(ClassLoader.getSystemClassLoader().getResourceAsStream("templates/paperTemplate.docx"))
            ).render(data)) {
            // 设置响应的内容类型和头信息
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition", "attachment; filename=\"exported_document.docx\"");
            // 写入输出流到响应
            try (OutputStream out = response.getOutputStream()) {
                template.write(out);
                //确保所有数据都写入输出流
                out.flush();
            } catch (IOException e) {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "导出失败: " + e.getMessage());
            }
        }*/
    }
}
