package com.supcon.train.course.service;

import cn.hutool.json.JSONObject;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.course.domain.bo.CourseBo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import com.supcon.train.course.domain.vo.CourseVo;

import java.util.Collection;
import java.util.Map;

/**
 * 课程接口
 *
 * @author lijiaxin
 * @date 2025-02-11
 */
public interface ICourseService {

    /**
     * 添加课程
     */
    Long addCourse(CourseBo courseBo);

    /**
     * 删除课程
     */
    Boolean deleteCourseByIds(Collection<Long> ids);

    /**
     * 更新课程
     */
    Boolean updateCourse(CourseBo courseBo);

    /**
     * 根据id查询课程
     */
    CourseVo selectCourseById(Long id);

    /**
     * 按条件查询
     */
    TableDataInfo<CourseVo> selectCourse(CourseBo courseBo, PageQuery pageQuery);

    /**
     * 发布/停止
     */
    Boolean publishOrStop(String state, String courseId);

    /**
     * 查询我的课程
     * @param name 课程名称
     * @param pageQuery 分页
     */
    TableDataInfo<CourseVo> selectMyCourse(String name, PageQuery pageQuery);

    /**
     * 查询课程概述
     * @param courseId 课程id
     */
    JSONObject getCourseGeneral(Long courseId);

    /**
     * 学员统计概况
     * @param courseId 课程id
     * @param name 学员名称
     * @param pageQuery 分页
     */
    TableDataInfo<Map<String, Object>> getStudentStatistic(Long courseId, String name, PageQuery pageQuery);

    /**
     * 任务统计概况
     * @param courseId 课程id
     * @param name 任务名称
     * @param pageQuery 分页
     */
    TableDataInfo<CourseTaskVo> getTaskStatistic(Long courseId, String name, PageQuery pageQuery);
}
