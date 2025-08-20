package com.supcon.train.course.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.ServiceException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.system.domain.vo.SysOssVo;
import com.supcon.system.mapper.SysDeptMapper;
import com.supcon.system.service.ISysOssService;
import com.supcon.train.course.domain.Course;
import com.supcon.train.course.domain.bo.CourseBo;
import com.supcon.train.course.domain.bo.CourseTaskBo;
import com.supcon.train.course.domain.vo.CourseTaskAnswerVo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import com.supcon.train.course.domain.vo.CourseVo;
import com.supcon.train.course.mapper.CourseMapper;
import com.supcon.train.course.mapper.CourseMemberMapper;
import com.supcon.train.course.mapper.CourseQuestionMapper;
import com.supcon.train.course.mapper.CourseTaskAnswerMapper;
import com.supcon.train.course.mapper.CourseTaskMapper;
import com.supcon.train.course.service.ICourseService;
import com.supcon.train.exam.domain.TrainExamReport;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;
import com.supcon.train.exam.domain.vo.TrainExamVo;
import com.supcon.train.exam.mapper.TrainExamMapper;
import com.supcon.train.exam.mapper.TrainExamReportMapper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 课程Service业务逻辑层处理
 *
 * @author lijiaxin
 * @date 2025-02-11
 */
@RequiredArgsConstructor
@Service
public class CourseServiceImpl implements ICourseService {

    private final CourseMapper courseMapper;

    private final ISysOssService ossService;

    private final CourseMemberMapper courseMemberMapper;

    private final SysDeptMapper sysDeptMapper;

    private final CourseTaskMapper courseTaskMapper;

    private final TrainExamReportMapper trainExamReportMapper;

    private final CourseQuestionMapper courseQuestionMapper;

    private final CourseTaskAnswerMapper courseTaskAnswerMapper;

    private final TrainExamReportMapper examReportMapper;

    private final TrainExamMapper examMapper;

    private final DecimalFormat df = new DecimalFormat("#0.00");

    /**
     * 添加课程
     */
    @Override
    public Long addCourse(CourseBo courseBo) {
        Course course = MapstructUtils.convert(courseBo, Course.class);
        course.setId(System.currentTimeMillis());
        course.setCreateBy(LoginHelper.getUserId());
        course.setCreateTime(new Date());
        if (StringUtils.isNotBlank(courseBo.getFileId())) {
            SysOssVo oss = ossService.getById(Convert.toLong(courseBo.getFileId()));
            if (ObjectUtil.isNotNull(oss)) {
                course.setFilePath(oss.getUrl());
            }
        }
        if (courseMapper.insert(course) > 0) {
            return course.getId();
        }

        return null;
    }

    /**
     * 批量删除课程
     * @param ids 课程id数组
     */
    @Override
    public Boolean deleteCourseByIds(Collection<Long> ids) {
        return courseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 更新课程
     */
    @Override
    public Boolean updateCourse(CourseBo courseBo) {
        CourseVo courseVo = courseMapper.selectCourseById(courseBo.getId());
        if (courseVo.getState().equals("1")) {
            throw new ServiceException("课程已发布，无法修改!");
        }
        Course course = MapstructUtils.convert(courseBo, Course.class);
        course.setUpdateBy(LoginHelper.getUserId());
        course.setUpdateTime(new Date());
        if (StringUtils.isNotBlank(courseBo.getFileId())) {
            SysOssVo oss = ossService.getById(Convert.toLong(courseBo.getFileId()));
            if (ObjectUtil.isNotNull(oss) &&
                (StringUtils.isBlank(course.getFilePath()) || !course.getFilePath().equals(oss.getUrl()))) {
                course.setFilePath(oss.getUrl());
            }
        }
        return courseMapper.updateById(course) > 0;
    }

    /**
     * 根据id查询课程
     */
    @Override
    public CourseVo selectCourseById(Long id) {
        return courseMapper.selectCourseById(id);
    }

    /**
     * 按条件查询
     * @param courseBo 查询条件
     * @param pageQuery 分页参数
     */
    @Override
    public TableDataInfo<CourseVo> selectCourse(CourseBo courseBo, PageQuery pageQuery) {
        // 判断当前角色
//        LambdaQueryWrapper<Course> wrapper = Wrappers.<Course>lambdaQuery()
//            .eq(true, Course::getDelFlag, '0')
//            .like(StringUtils.isNotBlank(courseBo.getName()), Course::getName, courseBo.getName())
//            .eq(courseBo.getCreateBy() != null, Course::getCreateBy, courseBo.getCreateBy())
//            .eq(StringUtils.isNotBlank(courseBo.getType()), Course::getType, courseBo.getType())
//            .eq(StringUtils.isNotBlank(courseBo.getState()), Course::getState, courseBo.getState())
//            .ge(courseBo.getStartTime() != null, Course::getStartTime, courseBo.getStartTime())
//            .le(courseBo.getEndTime() != null, Course::getEndTime, courseBo.getEndTime());
        Page<CourseVo> result = courseMapper.selectCourse(pageQuery.build(), courseBo);

        return TableDataInfo.build(result);
    }

    /**
     * 发布/停止
     * @param state 状态
     * @param courseId 课程id
     */
    @Override
    public Boolean publishOrStop(String state, String courseId) {
        return courseMapper.publishOrStop(state, courseId) > 0;
    }

    /**
     * 查询我的课程
     * @param name 课程名称
     * @param pageQuery 分页
     */
    @Override
    public TableDataInfo<CourseVo> selectMyCourse(String name, PageQuery pageQuery) {
        Long userId = LoginHelper.getUserId();
        if (userId == null || LoginHelper.getLoginUser() == null) {
            return new TableDataInfo<>();
        }
        Page<CourseVo> result = courseMapper.selectMyCourse(pageQuery.build(), userId, name);
        for (CourseVo course : result.getRecords()) {
            course.setProcess("0");
            course.setFinish("0");
            List<CourseTaskVo> taskList = courseTaskMapper.selectCourseTaskListById(course.getId());
            if (taskList != null && !taskList.isEmpty()) {
                int completeNum = 0;
                boolean flag = true;
                for (CourseTaskVo task : taskList) {
                    if (!task.getTaskType().equals("2")) {
                        List<CourseTaskAnswerVo> answerList =
                            courseTaskAnswerMapper.getTaskAnswerList(course.getId(), task.getId(), userId);
                        if (answerList != null && !answerList.isEmpty()) {
                            // 按照process降序
                            answerList.sort(Comparator.comparingInt(CourseTaskAnswerVo::getProcess).reversed());
                            CourseTaskAnswerVo answer = answerList.get(0);
                            if (answer.getProcess() == 100) {
                                completeNum++;
                            } else {
                                flag = false;
                            }
                        }
                    } else {
                        // 考试任务
                        List<TrainExamReportVo> reportList = examReportMapper.getReportList(
                            task.getExamId(), null, null, userId);
                        if (reportList != null && !reportList.isEmpty()) {
                            TrainExamReportVo examReport = reportList.get(0);
                            TrainExamVo exam = examMapper.selectVoById(examReport.getExamId());
                            if (examReport.getAllGetScore() >= examReport.getAllScore() * exam.getPassRate() / 100) {
                                completeNum++;
                            } else {
                                flag = false;
                            }
                        }
                    }
                }
                course.setProcess(String.format("%.2f", (double) completeNum / taskList.size() * 100));
                course.setFinish(flag ? "1" : "0");
            }
        }

        return TableDataInfo.build(result);
    }

    /**
     * 查询课程概述
     * @param courseId 课程id
     */
    @Override
    public JSONObject getCourseGeneral(Long courseId) {
        JSONObject resultObj = new JSONObject();
        long memberNum = 0;
        Long taskNum = 0L;
        Long paperToBeReviewedNum = 0L;
        Long courseQuestionNum = 0L;
        // 学员人数
        List<Long> userIdList = courseMemberMapper.selectUserIdList(courseId);
        memberNum = userIdList.size();
        resultObj.putOpt("memberNum", memberNum);
        // 课程任务数量
        taskNum = courseTaskMapper.getCourseTaskNum(courseId);
        resultObj.putOpt("taskNum", taskNum);
        // 待批阅试卷
        List<Long> examIdList = courseTaskMapper.selectExamIdList(courseId);
        if (examIdList != null && !examIdList.isEmpty()) {
            for (Long examId : examIdList) {
                paperToBeReviewedNum += trainExamReportMapper.selectCount(
                    new LambdaQueryWrapper<TrainExamReport>()
                        .eq(TrainExamReport::getExamId, examId)
                        .eq(TrainExamReport::getNeedReview, true));
            }
        }
        resultObj.putOpt("paperToBeReviewedNum", paperToBeReviewedNum);
        // 问答数量
        courseQuestionNum = courseQuestionMapper.selectCourseQuestionNum(courseId);
        resultObj.putOpt("courseQuestionNum", courseQuestionNum);

        return resultObj;
    }

    /**
     * 学员统计概况
     * @param courseId 课程id
     * @param name 学员名称
     * @param pageQuery 分页
     */
    @Override
    public TableDataInfo<Map<String, Object>> getStudentStatistic(Long courseId, String name, PageQuery pageQuery) {
        if (courseId == null) {
            throw new ServiceException("查询失败，课程id为空");
        }
        Page<Map<String, Object>> result = courseMapper.getStudentStatistic(pageQuery.build(), courseId, name);
        Long taskNum = courseTaskMapper.getCourseTaskNum(courseId);
        if (taskNum != null && taskNum != 0) {
            for (Map<String, Object> map : result.getRecords()) {
                if (map.get("sumProcess") == null) {
                    continue;
                }
                map.put("sumProcess", Convert.toDouble(map.get("sumProcess")) / taskNum > 100 ? 100 :
                    df.format(Convert.toDouble(map.get("sumProcess")) / taskNum));
            }
        }

        return TableDataInfo.build(result);
    }

    /**
     * 任务统计概况
     * @param courseId 课程id
     * @param name 任务名称
     * @param pageQuery 分页
     */
    @Override
    public TableDataInfo<CourseTaskVo> getTaskStatistic(Long courseId, String name, PageQuery pageQuery) {
        if (courseId == null) {
            throw new ServiceException("查询失败，课程id为空");
        }

        CourseTaskBo courseTaskBo = new CourseTaskBo();
        courseTaskBo.setCourseId(courseId);
        courseTaskBo.setName(StringUtils.isNotBlank(name) ? name : "");
        Page<CourseTaskVo> result = courseTaskMapper.selectCourseTaskList(pageQuery.build(), courseTaskBo);
        List<Long> userIdList = courseMemberMapper.selectUserIdList(courseId);
        for (CourseTaskVo task : result.getRecords()) {
            task.setSumProcess((double) 0);
            task.setCompleteRate("0");
            if (userIdList != null && !userIdList.isEmpty()) {
                Double sumProcess = (double) 0;
                int completeNum = 0;
                for (Long userId : userIdList) {
                    if (!task.getTaskType().equals("2")) {
                        List<CourseTaskAnswerVo> answerList =
                            courseTaskAnswerMapper.getTaskAnswerList(courseId, task.getId(), userId);
                        if (answerList != null && !answerList.isEmpty()) {
                            // 按照process降序
                            answerList.sort(Comparator.comparingInt(CourseTaskAnswerVo::getProcess).reversed());
                            CourseTaskAnswerVo answer = answerList.get(0);
                            sumProcess += answer.getProcess();
                            if (answer.getProcess() == 100) {
                                completeNum++;
                            }
                        }
                    } else {
                        // 考试任务
                        List<TrainExamReportVo> reportList = examReportMapper.getReportList(
                            task.getExamId(), null, null, userId);
                        if (reportList != null && !reportList.isEmpty()) {
                            TrainExamReportVo examReport = reportList.get(0);
                            TrainExamVo exam = examMapper.selectVoById(examReport.getExamId());
                            if (examReport.getAllGetScore() >= examReport.getAllScore() * exam.getPassRate() / 100) {
                                sumProcess += 100;
                                completeNum++;
                            }
                        }
                    }
                }
                task.setSumProcess(sumProcess / userIdList.size() > 100 ? 100 :
                    Double.parseDouble(df.format(sumProcess / userIdList.size())));
                task.setCompleteRate(String.format("%.2f", (double) completeNum / userIdList.size() * 100));
            }
        }

        return TableDataInfo.build(result);
    }
}
