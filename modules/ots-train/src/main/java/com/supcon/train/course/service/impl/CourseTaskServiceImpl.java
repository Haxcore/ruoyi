package com.supcon.train.course.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.ServiceException;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.system.domain.vo.SysOssVo;
import com.supcon.system.service.ISysOssService;
import com.supcon.train.course.domain.CourseTask;
import com.supcon.train.course.domain.bo.CourseTaskBo;
import com.supcon.train.course.domain.vo.CourseTaskAnswerVo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import com.supcon.train.course.domain.vo.CourseVo;
import com.supcon.train.course.mapper.CourseMapper;
import com.supcon.train.course.mapper.CourseTaskAnswerMapper;
import com.supcon.train.course.mapper.CourseTaskMapper;
import com.supcon.train.course.service.ICourseTaskService;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;
import com.supcon.train.exam.domain.vo.TrainExamVo;
import com.supcon.train.exam.mapper.TrainExamMapper;
import com.supcon.train.exam.mapper.TrainExamReportMapper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Date;
import java.util.List;

/**
 * 课程任务Service业务逻辑层处理
 *
 * @author lijiaxin
 * @date 2025-02-13
 */
@RequiredArgsConstructor
@Service
public class CourseTaskServiceImpl implements ICourseTaskService {

    private final CourseTaskMapper courseTaskMapper;

    private final ISysOssService ossService;

    private final CourseMapper courseMapper;

    private final CourseTaskAnswerMapper courseTaskAnswerMapper;

    private final TrainExamReportMapper examReportMapper;

    private final TrainExamMapper examMapper;

    /**
     * 添加课程任务
     */
    @Override
    public int addCourseTask(CourseTaskBo courseTaskBo) {
        CourseVo course = courseMapper.selectCourseById(courseTaskBo.getCourseId());
        if (course.getState().equals("1")) {
            throw new ServiceException("课程已发布，无法添加课程任务!");
        }
        CourseTask courseTask = MapstructUtils.convert(courseTaskBo, CourseTask.class);
        courseTask.setId(System.currentTimeMillis());
        courseTask.setCreateBy(LoginHelper.getUserId());
        courseTask.setCreateTime(new Date());
        if (StringUtils.isNotBlank(courseTaskBo.getFileId())) {
            SysOssVo oss = ossService.getById(Convert.toLong(courseTaskBo.getFileId()));
            if (ObjectUtil.isNotNull(oss)) {
                courseTask.setFilePath(oss.getUrl());
                courseTask.setFileName(oss.getOriginalName());
                courseTask.setFileSuffix(oss.getFileSuffix());
            } else {
                throw new BaseException("获取文件失败");
            }
        }
        // 添加考试任务
        // 考试的特有属性在courseTaskBo中定义即可
        if (courseTaskBo.getTaskType().equals("2") && courseTaskBo.getExamId() != null) {
//            TrainExamVo examVo = examService.getExamByPrimary(courseTask.getExamId());
            courseTask.setExamId(courseTaskBo.getExamId());
        }

        return courseTaskMapper.addCourseTask(courseTask);
    }

    /**
     * 修改课程任务
     */
    @Override
    public Boolean updateCourseTask(CourseTaskBo courseTaskBo) {
        CourseVo course = courseMapper.selectCourseById(courseTaskBo.getCourseId());
        if (course.getState().equals("1")) {
            throw new ServiceException("课程已发布，无法修改课程任务!");
        }
        CourseTask courseTask = MapstructUtils.convert(courseTaskBo, CourseTask.class);
        if (StringUtils.isNotBlank(courseTaskBo.getFileId())) {
            SysOssVo oss = ossService.getById(Convert.toLong(courseTaskBo.getFileId()));
            if (ObjectUtil.isNotNull(oss) &&
                (StringUtils.isBlank(courseTask.getFilePath()) || !courseTask.getFilePath().equals(oss.getUrl()))) {
                courseTask.setFilePath(oss.getUrl());
                courseTask.setFileName(oss.getOriginalName());
                courseTask.setFileSuffix(oss.getFileSuffix());
            }
        }
        courseTask.setUpdateBy(LoginHelper.getUserId());
        courseTask.setUpdateTime(new Date());

        return courseTaskMapper.updateById(courseTask) > 0;
    }

    /**
     * 删除课程任务
     * @param taskId 课程任务id
     */
    @Override
    public Boolean deleteCourseTaskById(Long taskId) {
        return courseTaskMapper.deleteCourseTaskById(taskId) > 0;
    }

    /**
     * 查询课程任务
     * @param pageQuery 分页参数
     */
    @Override
    public TableDataInfo<CourseTaskVo> selectCourseTaskList(CourseTaskBo courseTaskBo, PageQuery pageQuery) {
        Page<CourseTaskVo> result = courseTaskMapper.selectCourseTaskList(pageQuery.build(), courseTaskBo);
        return TableDataInfo.build(result);
    }

    /**
     * 查询课程任务详情
     * @param courseTaskId 课程任务id
     */
    @Override
    public CourseTaskVo selectCourseTaskById(Long courseTaskId) {
        return courseTaskMapper.selectCourseTaskById(courseTaskId);
    }

    /**
     * 查询学员课程任务
     * @param courseId 课程id
     */
    @Override
    public JSONArray selectMyCourseTaskList(Long courseId) {
        Long userId = LoginHelper.getUserId();
        if (userId == null || LoginHelper.getLoginUser() == null) {
            return new JSONArray();
        }
        JSONArray jsonArray = new JSONArray();
        List<CourseTaskVo> taskList = courseTaskMapper.selectCourseTaskListById(courseId);
        if (taskList != null && !taskList.isEmpty()) {
            for (CourseTaskVo task : taskList) {
                JSONObject jsonObject = task.getJSONData();
                jsonObject.putOpt("process", 0);
                jsonObject.putOpt("state", "未完成");
                if (!task.getTaskType().equals("2")) {
                    // 查询学员的任务记录
                    List<CourseTaskAnswerVo> answerList =
                        courseTaskAnswerMapper.getTaskAnswerList(courseId, task.getId(), userId);
                    if (answerList != null && !answerList.isEmpty()) {
                        // 按照process降序
                        answerList.sort(Comparator.comparingInt(CourseTaskAnswerVo::getProcess).reversed());
                        CourseTaskAnswerVo answer = answerList.get(0);
                        jsonObject.putOpt("process", answer.getProcess());
                        jsonObject.putOpt("state", answer.getProcess() == 100 ? "已完成" : "未完成");
                    }
                } else {
                    // 考试任务
                    List<TrainExamReportVo> reportList = examReportMapper.getReportList(
                        task.getExamId(), null, null, userId);
                    jsonObject.putOpt("canExam", "1");
                    if (reportList != null && !reportList.isEmpty()) {
                        TrainExamReportVo examReport = reportList.get(0);
                        TrainExamVo exam = examMapper.selectVoById(examReport.getExamId());
                        jsonObject.putOpt("process", examReport.getAllGetScore());
                        jsonObject.putOpt("state",
                            examReport.getAllGetScore() >= examReport.getAllScore() * exam.getPassRate() / 100 ?
                                "已完成" : "未通过");
                        if (jsonObject.getStr("state").equals("已完成") ||
                            reportList.size() >= exam.getFixedCount() + 1) {
                            // 已完成或不能补考
                            jsonObject.putOpt("canExam", "0");
                        }
                    }
                }
                jsonArray.add(jsonObject);
            }
        }

        return jsonArray;
    }
}
