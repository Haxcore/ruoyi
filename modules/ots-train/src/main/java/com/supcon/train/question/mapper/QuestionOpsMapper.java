package com.supcon.train.question.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.question.domain.QuestionOps;
import com.supcon.train.question.domain.vo.QuestionOpsVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface QuestionOpsMapper extends BaseMapperPlus<QuestionOps, QuestionOpsVo> {

}
