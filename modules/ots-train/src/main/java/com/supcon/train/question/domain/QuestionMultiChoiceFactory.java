package com.supcon.train.question.domain;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.train.exam.domain.TrainQuestionAnswer;
import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.domain.vo.QuestionOpsVo;
import com.supcon.train.question.service.impl.QuestionBaseServiceImpl;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = false)
public class QuestionMultiChoiceFactory implements QuestionFactory {

    @Override
    public QuestionBase update(QuestionBaseBo bo, QuestionBaseServiceImpl questionBaseService) {
        return QuestionFactory.super.update(bo, questionBaseService);
    }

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
        //填空题自动评分
        List<QuestionOpsVo> options = qvo.getOptions();
        if(options.isEmpty()){
            return 0;
        }
        double originScore = ts.getOriginScore();

        String answer = ts.getAnswerText();

        if(!StringUtils.isNotBlank(answer)){
            return 0;
        }

        String questionAnswer=qvo.getAnswer();

        // 将字符串答案转为 List
        List<String> userAnswers = parseAnswer(answer);

        List<String> correctAnswers = parseAnswer(questionAnswer);

        // 比较答案
        if (areAnswersCorrect(userAnswers, correctAnswers)) {
            return originScore; // 返回原始分数，如果答案正确
        }
        return 0;
    }
    // 将字符串答案解析为 List
    private List<String> parseAnswer(String answer) {
        // 使用 Jackson 将 JSON 转为 List
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(answer, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            return new ArrayList<>(); // 返回空列表以防解析失败
        }
    }
    // 判断答案是否正确
    private boolean areAnswersCorrect(List<String> userAnswers, List<String> correctAnswers) {
        Set<String> userAnswerSet = new HashSet<>(userAnswers);
        Set<String> correctAnswerSet = new HashSet<>(correctAnswers);
        return userAnswerSet.equals(correctAnswerSet); // 对比两个集合是否相等
    }
}
