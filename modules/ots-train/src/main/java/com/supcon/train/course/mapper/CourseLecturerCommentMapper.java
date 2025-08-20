package com.supcon.train.course.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseLecturerComment;
import com.supcon.train.course.domain.vo.CourseLecturerCommentVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * 课程讲师评价Mapper接口
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Mapper
public interface CourseLecturerCommentMapper extends BaseMapperPlus<CourseLecturerComment, CourseLecturerCommentVo> {

    int addCourseLecturerComment(CourseLecturerComment courseLecturerComment);

    List<CourseLecturerCommentVo> queryCourseLecturerComment(Long courseId, Long commentId, Long userId);

    List<Map<String, Object>> queryCourseLecturerRadar(Long courseId, List<String> lecturerIdList);
}
