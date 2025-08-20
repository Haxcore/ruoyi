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
public class QuestionFillTheBlankFactory implements QuestionFactory{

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
        String answer = ts.getAnswerText();
        if(!StringUtils.isNotBlank(answer)){
            return 0;
        }
        String[] fillAnswer=null;
        double originScore = ts.getOriginScore();
        double scoreGet = 0;
        double opsScore=0;
        int rightNum = 0;
        //TODO 逗号分隔无法解决非法字符，后续修改为复杂符号分隔
        fillAnswer=answer.split(",");
        for (int i=0;i<options.size();i++){
            QuestionOpsVo vo = options.get(i);
            opsScore+=vo.getScore();
            if(fillAnswer.length>=i+1){
                if(fillAnswer[i].equals(vo.getOpsContent())){
                    rightNum++;
                    scoreGet+=vo.getScore();
                }
            }
        }
        if(opsScore!=0){
            scoreGet = originScore * scoreGet / opsScore;
        }else{
            scoreGet = originScore * ((double) rightNum /options.size());
        }
        return scoreGet;
    }
}
