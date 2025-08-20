package com.supcon.train.course.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseTaskAnswer;
import com.supcon.train.course.domain.vo.CourseTaskAnswerVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 课程任务记录Mapper接口
 *
 * @author lijiaxin
 * @date 2025-02-19
 */
@Mapper
public interface CourseTaskAnswerMapper extends BaseMapperPlus<CourseTaskAnswer, CourseTaskAnswerVo> {

    int addCourseTaskAnswer(CourseTaskAnswer courseTaskAnswer);

    Page<CourseTaskAnswerVo> selectCourseTaskAnswer(Page<Object> build, Long courseId, Long taskId);

    List<CourseTaskAnswerVo> getTaskAnswerList(Long courseId, Long taskId, Long userId);
}
