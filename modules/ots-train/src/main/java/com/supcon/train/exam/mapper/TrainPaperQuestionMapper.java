package com.supcon.train.exam.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainPaperQuestion;
import com.supcon.train.exam.domain.vo.TrainPaperQuestionVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TrainPaperQuestionMapper extends BaseMapperPlus<TrainPaperQuestion, TrainPaperQuestionVo> {

}
