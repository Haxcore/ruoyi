package com.supcon.train.question.domain;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.train.exam.domain.TrainQuestionAnswer;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.domain.vo.QuestionOpsVo;
import com.supcon.train.question.service.impl.QuestionBaseServiceImpl;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class QuestionSingleChoiceFactory implements QuestionFactory {

    @Override
    public QuestionBaseVo getQuestionInfo(Long qid, QuestionBaseServiceImpl questionBaseService) {

        QuestionBaseVo vo=questionBaseService.baseMapper.selectVoById(qid);

        List<QuestionOpsVo> options=questionBaseService.opsMapper.selectVoList(new LambdaQueryWrapper<QuestionOps>()
            .eq(QuestionOps::getQId, qid).orderByAsc(QuestionOps::getSortOrder));

        vo.setOptions(options);

        return vo;
    }
    @Override
    public double calculateScore(QuestionBaseVo qvo, TrainQuestionAnswer ts) {
        //填空题自动评分
        List<QuestionOpsVo> options = qvo.getOptions();
        if(options.isEmpty()){
            return 0;
        }
        if(!StringUtils.isNotBlank(ts.getAnswerText())){
            return 0;
        }
        if(ts.getAnswerText().equals(qvo.getAnswer())){
            return ts.getOriginScore();
        }
        return 0;
    }
}
