package com.supcon.ots.develop.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.Questions;
import com.supcon.ots.develop.domain.vo.QuestionsVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 问卷问题Mapper接口
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
@Mapper
public interface QuestionsMapper extends BaseMapperPlus<Questions, QuestionsVo> {

}
