package com.supcon.train.course.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseQuestionAnswer;
import com.supcon.train.course.domain.vo.CourseQuestionAnswerVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 课程问答回答Mapper接口
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Mapper
public interface CourseQuestionAnswerMapper extends BaseMapperPlus<CourseQuestionAnswer, CourseQuestionAnswerVo> {

    int addCourseQuestionAnswer(CourseQuestionAnswer courseQuestionAnswer);
}
