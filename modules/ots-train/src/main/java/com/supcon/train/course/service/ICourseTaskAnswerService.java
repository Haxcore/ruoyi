package com.supcon.train.course.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.course.domain.bo.CourseTaskAnswerBo;
import com.supcon.train.course.domain.vo.CourseTaskAnswerVo;

/**
 * 课程任务记录接口
 *
 * @author lijiaxin
 * @date 2025-02-19
 */
public interface ICourseTaskAnswerService {

    /**
     * 添加课程任务记录
     */
    int addCourseTaskAnswer(CourseTaskAnswerBo courseTaskAnswerBo);

    /**
     * 查询课程任务记录
     * @param courseId 课程id
     * @param taskId 课程任务id
     * @param pageQuery 分页参数
     */
    TableDataInfo<CourseTaskAnswerVo> selectCourseTaskAnswer(Long courseId, Long taskId, PageQuery pageQuery);
}
