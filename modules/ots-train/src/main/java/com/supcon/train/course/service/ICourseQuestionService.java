package com.supcon.train.course.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.course.domain.bo.CourseQuestionAnswerBo;
import com.supcon.train.course.domain.bo.CourseQuestionBo;
import com.supcon.train.course.domain.vo.CourseQuestionVo;

public interface ICourseQuestionService {

    /**
     * 添加课程问答
     */
    int addCourseQuestion(CourseQuestionBo courseQuestionBo);

    /**
     * 修改课程问答
     */
    Boolean updateCourseQuestion(CourseQuestionBo courseQuestionBo);

    /**
     * 开放/关闭课程问答
     */
    Boolean openOrClose(String id, String state);

    /**
     * 添加课程问答回答
     */
    int addCourseQuestionAnswer(CourseQuestionAnswerBo courseQuestionAnswerBo);

    /**
     * 修改课程问答回答
     */
    Boolean updateCourseQuestionAnswer(CourseQuestionAnswerBo courseQuestionAnswerBo);

    /**
     * 查询课程问答及回答
     * @param courseId 课程id
     * @param taskId 课程任务id
     * @param content 问题内容
     * @param pageQuery 分页
     */
    TableDataInfo<CourseQuestionVo> selectCourseQuestionList(Long courseId, Long taskId,
                                                             String content, PageQuery pageQuery);

    /**
     * 删除课程问答回答
     * @param answerId 回答id
     */
    Boolean deleteCourseQuestionAnswerById(Long answerId);
}
