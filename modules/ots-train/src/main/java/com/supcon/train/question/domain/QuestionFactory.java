package com.supcon.train.question.domain;

import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.train.exam.domain.TrainQuestionAnswer;
import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.service.impl.QuestionBaseServiceImpl;

public interface QuestionFactory {

    default QuestionBase createQuestion(QuestionBaseBo bo, QuestionBaseServiceImpl questionBaseService){

        QuestionBase question= MapstructUtils.convert(bo, QuestionBase.class);
        if (question != null) {
            questionBaseService.getBaseMapper().insertOrUpdate(question);
            bo.setId(question.getId());
            questionBaseService.clearQuestionOps(bo);
            questionBaseService.insertQuestionOps(bo);
        }
        return question;
    }
    default QuestionBase update(QuestionBaseBo bo, QuestionBaseServiceImpl questionBaseService){
        return null;
    }

    QuestionBaseVo getQuestionInfo(Long qid, QuestionBaseServiceImpl questionBaseService);

    default double calculateScore(QuestionBaseVo qvo, TrainQuestionAnswer answer){
        return 0d;
    }
}
