package com.supcon.train.question.domain;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.train.exam.domain.TrainQuestionAnswer;
import com.supcon.train.question.annotation.QuestionType;
import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.bo.QuestionOpsMatchBo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.domain.vo.QuestionOpsMatchVo;
import com.supcon.train.question.domain.vo.QuestionOpsVo;
import com.supcon.train.question.service.impl.QuestionBaseServiceImpl;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class QuestionMatchFactory implements QuestionFactory {
    @Override
    public QuestionBase createQuestion(QuestionBaseBo bo, QuestionBaseServiceImpl questionBaseService) {
        QuestionBase question=QuestionFactory.super.createQuestion(bo,questionBaseService);
        if (question != null) {
            //连线题添加中间表保存连线配置
            List<QuestionOpsMatchBo> mos = bo.getMatchOps();
            List<QuestionOpsMatch> qm = new ArrayList<>();
            for (QuestionOpsMatchBo mbo:mos) {
                QuestionOpsMatch tops= MapstructUtils.convert(mbo, QuestionOpsMatch.class);
                if (tops != null) {
                    tops.setQid(question.getId());
                    qm.add(tops);
                }
            }
            if(!qm.isEmpty()){
                questionBaseService.questionOpsMatchMapper.insertOrUpdateBatch(qm);
            }
        }
        return question;
    }

    @Override
    public QuestionBaseVo getQuestionInfo(Long qid, QuestionBaseServiceImpl questionBaseService) {

        return questionBaseService.baseMapper.getQuestionInfo(qid, QuestionType.MATCH.toString());
    }
    @Override
    public double calculateScore(QuestionBaseVo qvo, TrainQuestionAnswer ts) {

        List<QuestionOpsVo> options = qvo.getOptions();
        if(options.isEmpty()){
            return 0;
        }
        if(!StringUtils.isNotBlank(ts.getAnswerText())){
            return 0;
        }
        List<QuestionOpsMatchVo> opsMatches = qvo.getOpsMatches();
        double rightNum=0;
        //根据匹配规则进行判断
        JSONObject json=new JSONObject();
        if(!ts.getAnswerText().isEmpty())
            json = JSONUtil.parseObj(ts.getAnswerText());

        for (QuestionOpsMatchVo vo : opsMatches) {
           Object code=json.get(vo.getOption_aid().toString());
           if(vo.getOption_bid().toString().equals(code)){
               rightNum++;
           }
        }

        return ts.getOriginScore()*rightNum/opsMatches.size();
    }
}
