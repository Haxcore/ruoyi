package com.supcon.train.course.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseComment;
import com.supcon.train.course.domain.vo.CourseCommentVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 课程评价Mapper接口
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Mapper
public interface CourseCommentMapper extends BaseMapperPlus<CourseComment, CourseCommentVo> {

    int addCourseComment(CourseComment courseComment);

    List<CourseCommentVo> queryCourseComment(Long courseId, Long userId);
}
