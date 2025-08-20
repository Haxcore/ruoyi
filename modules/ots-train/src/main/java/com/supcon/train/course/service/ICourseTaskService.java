package com.supcon.train.course.service;

import cn.hutool.json.JSONArray;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.course.domain.bo.CourseTaskBo;
import com.supcon.train.course.domain.vo.CourseTaskVo;

/**
 * 课程接口
 *
 * @author lijiaxin
 * @date 2025-02-13
 */
public interface ICourseTaskService {

    /**
     * 添加课程任务
     */
    int addCourseTask(CourseTaskBo courseTaskBo);

    /**
     * 修改课程任务
     */
    Boolean updateCourseTask(CourseTaskBo courseTaskBo);

    /**
     * 删除课程任务
     * @param taskId 课程任务id
     */
    Boolean deleteCourseTaskById(Long taskId);

    /**
     * 查询课程任务
     */
    TableDataInfo<CourseTaskVo> selectCourseTaskList(CourseTaskBo courseTaskBo, PageQuery pageQuery);

    /**
     * 查询课程任务详情
     */
    CourseTaskVo selectCourseTaskById(Long courseTaskId);

    /**
     * 查询学员课程任务
     * @param courseId 课程id
     */
    JSONArray selectMyCourseTaskList(Long courseId);
}
