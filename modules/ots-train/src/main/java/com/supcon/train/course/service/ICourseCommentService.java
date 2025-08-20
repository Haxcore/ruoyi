package com.supcon.train.course.service;

import cn.hutool.json.JSONObject;

/**
 * 课程评价接口
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
public interface ICourseCommentService {

    /**
     * 添加课程评价
     */
    Long addCourseComment(JSONObject jsonObject);

    /**
     * 查询个人课程评价
     * @param courseId 课程id
     */
    JSONObject queryCourseComment(Long courseId);

    /**
     * 查询课程评价综合数据
     * @param courseId 课程id
     */
    JSONObject queryCourseCommentRate(Long courseId);

    /**
     * 修改课程评价
     */
    Boolean updateCourseComment(JSONObject jsonObject);

    /**
     * 删除课程评价
     */
    Boolean deleteCourseComment(JSONObject jsonObject);
}
