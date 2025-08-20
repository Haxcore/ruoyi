package com.supcon.ots.develop.mapper;

import com.supcon.ots.develop.domain.CourseQuestionnaire;
import com.supcon.ots.develop.domain.vo.CourseQuestionnaireVo;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 课程问卷Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-09-06
 */
@Mapper
public interface CourseQuestionnaireMapper extends BaseMapperPlus<CourseQuestionnaire, CourseQuestionnaireVo> {

    List<CourseQuestionnaireVo> selectVoByPjId(@Param("projectId") Long projectId);

    CourseQuestionnaireVo selectQuestionnaireVoById(@Param("questionnaireId") Long questionnaireId);
}
