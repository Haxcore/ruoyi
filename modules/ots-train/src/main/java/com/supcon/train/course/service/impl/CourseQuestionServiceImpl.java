package com.supcon.train.course.service.impl;

import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.system.domain.vo.SysOssVo;
import com.supcon.system.service.ISysOssService;
import com.supcon.train.course.domain.CourseQuestion;
import com.supcon.train.course.domain.CourseQuestionAnswer;
import com.supcon.train.course.domain.bo.CourseQuestionAnswerBo;
import com.supcon.train.course.domain.bo.CourseQuestionBo;
import com.supcon.train.course.domain.vo.CourseQuestionAnswerVo;
import com.supcon.train.course.domain.vo.CourseQuestionVo;
import com.supcon.train.course.mapper.CourseQuestionAnswerMapper;
import com.supcon.train.course.mapper.CourseQuestionMapper;
import com.supcon.train.course.service.ICourseQuestionService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 课程问答Service业务逻辑层处理
 *
 * @author lijiaxin
 * @date 2025-03-03
 */
@RequiredArgsConstructor
@Service
public class CourseQuestionServiceImpl implements ICourseQuestionService {

    private final CourseQuestionMapper courseQuestionMapper;

    private final CourseQuestionAnswerMapper courseQuestionAnswerMapper;

    private final ISysOssService ossService;

    /**
     * 添加课程问答
     */
    @Override
    public int addCourseQuestion(CourseQuestionBo courseQuestionBo) {
        CourseQuestion courseQuestion = MapstructUtils.convert(courseQuestionBo, CourseQuestion.class);
        courseQuestion.setId(System.currentTimeMillis());
        courseQuestion.setUserId(LoginHelper.getUserId());
        courseQuestion.setCreateBy(LoginHelper.getUserId());
        courseQuestion.setCreateTime(new Date());
        courseQuestion.setState("0");

        return courseQuestionMapper.addCourseQuestion(courseQuestion);
    }

    /**
     * 修改课程问答
     */
    @Override
    public Boolean updateCourseQuestion(CourseQuestionBo courseQuestionBo) {
        CourseQuestion courseQuestion = MapstructUtils.convert(courseQuestionBo, CourseQuestion.class);
        courseQuestion.setUpdateBy(LoginHelper.getUserId());
        courseQuestion.setUpdateTime(new Date());

        return courseQuestionMapper.updateById(courseQuestion) > 0;
    }

    /**
     * 开放/关闭课程问答
     * @param id 课程问答id
     * @param state 状态，是否关闭
     */
    @Override
    public Boolean openOrClose(String id, String state) {
        return courseQuestionMapper.openOrClose(id, state) > 0;
    }

    /**
     * 添加课程问答回答
     */
    @Override
    public int addCourseQuestionAnswer(CourseQuestionAnswerBo courseQuestionAnswerBo) {
        CourseQuestionAnswer courseQuestionAnswer = MapstructUtils.convert(courseQuestionAnswerBo, CourseQuestionAnswer.class);
        courseQuestionAnswer.setAnswerId(System.currentTimeMillis());
        courseQuestionAnswer.setUserId(LoginHelper.getUserId());
        courseQuestionAnswer.setCreateBy(LoginHelper.getUserId());
        courseQuestionAnswer.setCreateTime(new Date());

        return courseQuestionAnswerMapper.addCourseQuestionAnswer(courseQuestionAnswer);
    }

    /**
     * 修改课程问答回答
     */
    @Override
    public Boolean updateCourseQuestionAnswer(CourseQuestionAnswerBo courseQuestionAnswerBo) {
        CourseQuestionAnswer courseQuestionAnswer = MapstructUtils.convert(courseQuestionAnswerBo, CourseQuestionAnswer.class);
        courseQuestionAnswer.setUpdateBy(LoginHelper.getUserId());
        courseQuestionAnswer.setUpdateTime(new Date());

        return courseQuestionAnswerMapper.updateById(courseQuestionAnswer) > 0;
    }

    /**
     * 查询课程问答及回答
     * @param courseId 课程id
     * @param taskId 课程任务id
     * @param content 问题内容
     * @param pageQuery 分页
     */
    @Override
    public TableDataInfo<CourseQuestionVo> selectCourseQuestionList(Long courseId, Long taskId, String content,
                                                                    PageQuery pageQuery) {
        Page<CourseQuestionVo> result = courseQuestionMapper.selectCourseQuestionList(pageQuery.build(),
            courseId, taskId, content);
        for (CourseQuestionVo questionVo : result.getRecords()) {
            if (StringUtils.isNotBlank(questionVo.getQuestionAvatar())) {
                SysOssVo oss = ossService.getById(Convert.toLong(questionVo.getQuestionAvatar()));
                questionVo.setQuestionAvatar(oss != null && oss.getUrl() != null ? oss.getUrl() : "");
            }
            if (questionVo.getAnswers() != null && !questionVo.getAnswers().isEmpty()) {
                for (CourseQuestionAnswerVo answerVo : questionVo.getAnswers()) {
                    SysOssVo oss = StringUtils.isBlank(answerVo.getReplyAvatar()) ? null :
                        ossService.getById(Convert.toLong(answerVo.getReplyAvatar()));
                    answerVo.setReplyAvatar(oss != null && oss.getUrl() != null ? oss.getUrl() : "");
                }
            }
        }

        return TableDataInfo.build(result);
    }

    /**
     * 删除课程问答回答
     * @param answerId 回答id
     */
    @Override
    public Boolean deleteCourseQuestionAnswerById(Long answerId) {
        return courseQuestionAnswerMapper.deleteById(answerId) > 0;
    }
}
