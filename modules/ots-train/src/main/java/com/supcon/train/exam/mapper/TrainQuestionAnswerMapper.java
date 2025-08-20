package com.supcon.train.exam.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainQuestionAnswer;
import com.supcon.train.exam.domain.vo.TrainQuestionAnswerVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 题目答案Mapper
 */
@Mapper
public interface TrainQuestionAnswerMapper extends BaseMapperPlus<TrainQuestionAnswer, TrainQuestionAnswerVo> {

}
