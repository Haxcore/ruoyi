package com.supcon.train.course.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseTask;
import com.supcon.train.course.domain.bo.CourseTaskBo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 课程任务Mapper接口
 *
 * @author lijiaxin
 * @date 2025-02-13
 */
@Mapper
public interface CourseTaskMapper extends BaseMapperPlus<CourseTask, CourseTaskVo> {

    int addCourseTask(CourseTask courseTask);

    int deleteCourseTaskById(Long taskId);

    Page<CourseTaskVo> selectCourseTaskList(Page<Object> build, CourseTaskBo courseTaskBo);

    CourseTaskVo selectCourseTaskById(Long taskId);

    List<Long> selectExamIdList(Long courseId);

    Long getCourseTaskNum(Long courseId);

    List<CourseTaskVo> selectCourseTaskListById(Long courseId);
}
