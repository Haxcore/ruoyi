package com.supcon.train.question.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.question.domain.QuestionOpsMatch;
import com.supcon.train.question.domain.vo.QuestionOpsMatchVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface QuestionOpsMatchMapper extends BaseMapperPlus<QuestionOpsMatch, QuestionOpsMatchVo> {

}
