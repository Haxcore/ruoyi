package com.supcon.train.course.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.system.domain.vo.SysUserVo;
import com.supcon.system.mapper.SysUserMapper;
import com.supcon.train.course.domain.CourseTaskAnswer;
import com.supcon.train.course.domain.bo.CourseTaskAnswerBo;
import com.supcon.train.course.domain.vo.CourseTaskAnswerVo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import com.supcon.train.course.mapper.CourseTaskAnswerMapper;
import com.supcon.train.course.mapper.CourseTaskMapper;
import com.supcon.train.course.service.ICourseTaskAnswerService;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;
import com.supcon.train.exam.domain.vo.TrainExamVo;
import com.supcon.train.exam.mapper.TrainExamMapper;
import com.supcon.train.exam.mapper.TrainExamReportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 课程任务记录Service业务逻辑层处理
 *
 * @author lijiaxin
 * @date 2025-02-19
 */
@RequiredArgsConstructor
@Service
public class CourseTaskAnswerServiceImpl implements ICourseTaskAnswerService {

    private final CourseTaskAnswerMapper courseTaskAnswerMapper;

    private final CourseTaskMapper courseTaskMapper;

    private final SysUserMapper sysUserMapper;

    private final TrainExamReportMapper examReportMapper;

    private final TrainExamMapper examMapper;

    /**
     * 添加课程任务记录
     */
    @Override
    public int addCourseTaskAnswer(CourseTaskAnswerBo courseTaskAnswerBo) {
        CourseTaskAnswer courseTaskAnswer = MapstructUtils.convert(courseTaskAnswerBo, CourseTaskAnswer.class);
        courseTaskAnswer.setId(System.currentTimeMillis());
        courseTaskAnswer.setUserId(LoginHelper.getUserId());
        courseTaskAnswer.setCreateBy(LoginHelper.getUserId());
        courseTaskAnswer.setCreateTime(new Date());
        CourseTaskVo courseTaskVo = courseTaskMapper.selectCourseTaskById(courseTaskAnswerBo.getTaskId());
        if (courseTaskAnswerBo.getUseTime() != null &&
            courseTaskAnswerBo.getUseTime() >= courseTaskVo.getMinViewTime()) {
            courseTaskAnswer.setProcess(100);
        } else {
            courseTaskAnswer.setProcess(0);
        }

        return courseTaskAnswerMapper.addCourseTaskAnswer(courseTaskAnswer);
    }

    /**
     * 查询课程任务记录
     * @param courseId 课程id
     * @param taskId 课程任务id
     * @param pageQuery 分页参数
     */
    @Override
    public TableDataInfo<CourseTaskAnswerVo> selectCourseTaskAnswer(Long courseId, Long taskId, PageQuery pageQuery) {
        Page<CourseTaskAnswerVo> result = courseTaskAnswerMapper.selectCourseTaskAnswer(pageQuery.build(), courseId, taskId);
        for (CourseTaskAnswerVo taskAnswer : result.getRecords()) {
            CourseTaskVo task = courseTaskMapper.selectCourseTaskById(taskAnswer.getTaskId());
            if (task != null) {
                taskAnswer.setTaskName(task.getName());
                SysUserVo sysUser = sysUserMapper.selectVoById(taskAnswer.getUserId());
                taskAnswer.setUserName(sysUser.getNickName());
                if (task.getTaskType().equals("2") && taskAnswer.getExamReportId() != null) {
                    // 根据考试报告查询成绩
                    TrainExamReportVo examReport = examReportMapper.selectReportDetail(taskAnswer.getExamReportId());
                    taskAnswer.setExamSnapPath(StringUtils.isNotBlank(examReport.getOssId()) ? examReport.getOssId() : "");
                    TrainExamVo exam = examMapper.selectVoById(examReport.getExamId());
                    if (examReport.getAllGetScore() >= examReport.getAllScore() * exam.getPassRate() / 100) {
                        taskAnswer.setProcess(100);
                    }
                }
            }
        }

        return TableDataInfo.build(result);
    }
}
