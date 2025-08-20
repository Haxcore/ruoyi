package com.supcon.train.question.listener;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.supcon.common.core.exception.ServiceException;
import com.supcon.common.core.utils.SpringUtils;
import com.supcon.common.excel.core.ExcelListener;
import com.supcon.common.excel.core.ExcelResult;
import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.vo.QuestionBaseImportVo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.mapper.QuestionBaseMapper;
import com.supcon.train.question.service.IQuestionBaseService;
import lombok.extern.slf4j.Slf4j;
import java.util.List;

/**
 * 试题库自定义导入
 */
@Slf4j
public class QuestionImportListener extends AnalysisEventListener<QuestionBaseImportVo> implements ExcelListener<QuestionBaseImportVo> {

    private final QuestionBaseMapper baseMapper;

    private final IQuestionBaseService questionBaseService;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        super.onException(exception, context);
    }
    public QuestionImportListener() {
        this.baseMapper = SpringUtils.getBean(QuestionBaseMapper.class);
        this.questionBaseService = SpringUtils.getBean(IQuestionBaseService.class);
    }

    /**
     * 处理每行题目
     * @param vo 导入视图类
     * @param context 分析上下分
     */
    @Override
    public void invoke(QuestionBaseImportVo vo, AnalysisContext context) {
        QuestionBaseVo qvo = baseMapper.selectVoById(vo.getId());
        try{
            //当传入题目id时进行更新题目
            QuestionBaseBo bo = BeanUtil.toBean(vo, QuestionBaseBo.class);
            boolean flag = this.questionBaseService.addQuestion(bo);
            if(flag){
                successNum++;
            }else{
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、题目 ").append(vo.getQuestionTitle()).append(" 导入失败");
            }
        }catch (Exception e){
            failureNum++;
            String msg = "<br/>" + failureNum + "、题目 " + vo.getQuestionTitle() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
        System.out.println("invoke");
    }
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }
    @Override
    public ExcelResult<QuestionBaseImportVo> getExcelResult() {
        return new ExcelResult<>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<QuestionBaseImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }
}
