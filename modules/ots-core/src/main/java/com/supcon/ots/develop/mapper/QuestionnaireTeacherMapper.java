package com.supcon.ots.develop.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.QuestionnaireTeacher;
import org.apache.ibatis.annotations.Mapper;

/**
 * 问卷与讲师关联Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-09-18
 */
@Mapper
public interface QuestionnaireTeacherMapper extends BaseMapperPlus<QuestionnaireTeacher, QuestionnaireTeacher> {

}
