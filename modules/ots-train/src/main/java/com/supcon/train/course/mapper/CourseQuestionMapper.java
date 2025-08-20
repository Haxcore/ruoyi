package com.supcon.train.course.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseQuestion;
import com.supcon.train.course.domain.vo.CourseQuestionVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 课程问答Mapper接口
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@Mapper
public interface CourseQuestionMapper extends BaseMapperPlus<CourseQuestion, CourseQuestionVo> {

    int addCourseQuestion(CourseQuestion courseQuestion);

    int openOrClose(String id, String state);

    Page<CourseQuestionVo> selectCourseQuestionList(Page<Object> build, @Param("courseId") Long courseId,
                                                    @Param("taskId") Long taskId, @Param("content") String content);

    Long selectCourseQuestionNum(Long courseId);
}
