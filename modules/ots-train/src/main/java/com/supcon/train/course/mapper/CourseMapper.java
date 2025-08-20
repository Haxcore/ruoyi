package com.supcon.train.course.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.Course;
import com.supcon.train.course.domain.bo.CourseBo;
import com.supcon.train.course.domain.vo.CourseVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * 课程Mapper接口
 *
 * @author lijiaxin
 * @date 2025-02-10
 */
@Mapper
public interface CourseMapper extends BaseMapperPlus<Course, CourseVo> {

    int addCourse(Course course);

    int deleteCourseById(Long id);

    int updateCourse(CourseVo courseVo);

    CourseVo selectCourseById(Long id);

    Page<CourseVo> selectCourse(Page<Object> build, @Param("courseBo") CourseBo courseBo);

    int publishOrStop(String state, String courseId);

    Page<CourseVo> selectMyCourse(Page<Object> build, Long userId, String name);

    Page<Map<String, Object>> getStudentStatistic(Page<Object> build, Long courseId, String name);

    Page<Map<String, Object>> getTaskStatistic(Page<Object> build, Long courseId, String name);
}
