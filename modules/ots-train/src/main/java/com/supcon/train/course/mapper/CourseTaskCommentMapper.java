package com.supcon.train.course.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseTaskComment;
import com.supcon.train.course.domain.vo.CourseTaskCommentVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * 课程任务评价Mapper接口
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Mapper
public interface CourseTaskCommentMapper extends BaseMapperPlus<CourseTaskComment, CourseTaskCommentVo> {

    int addCourseTaskComment(CourseTaskComment courseTaskComment);

    List<CourseTaskCommentVo> queryCourseTaskComment(Long commentId, Long userId);

    List<CourseTaskCommentVo> queryAllCourseTaskComment(Long courseId);

    List<Map<String, Object>> queryCourseTaskRadar(Long courseId);
}
