package com.supcon.train.question.domain;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.train.exam.domain.TrainQuestionAnswer;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.domain.vo.QuestionOpsVo;
import com.supcon.train.question.service.impl.QuestionBaseServiceImpl;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.text.similarity.LevenshteinDistance;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class QuestionQuestFactory implements QuestionFactory {

    @Override
    public QuestionBaseVo getQuestionInfo(Long qid, QuestionBaseServiceImpl questionBaseService) {
        QuestionBaseVo vo=questionBaseService.baseMapper.selectVoById(qid);

        List<QuestionOpsVo> options=questionBaseService.opsMapper.selectVoList(new LambdaQueryWrapper<QuestionOps>()
            .eq(QuestionOps::getQId, qid));

        vo.setOptions(options);

        return vo;
    }
    @Override
    public double calculateScore(QuestionBaseVo qvo, TrainQuestionAnswer ts) {
        //问答题自动阅卷
        //TODO 改为AI自动阅卷 临时方案根据字符串相似度评分呢
        //ts.setQuestionAnswer(qvo.getDetail());
        if(!StringUtils.isNotBlank(ts.getAnswerText())){
            return 0;
        }
        LevenshteinDistance levenshtein = new LevenshteinDistance();
        if(qvo.getDetail()==null||qvo.getDetail().isEmpty()||ts.getAnswerText().isEmpty()){
            return 0;
        }
        int distance = levenshtein.apply(qvo.getDetail(), ts.getAnswerText());

        double score = 1.0 - (double) distance / Math.max(qvo.getDetail().length(), ts.getAnswerText().length());

        return score >= 0 ? score : 0;
    }
}
