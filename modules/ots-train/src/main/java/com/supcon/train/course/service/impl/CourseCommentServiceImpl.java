package com.supcon.train.course.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.common.domain.vo.TeacherVo;
import com.supcon.ots.common.mapper.TeacherMapper;
import com.supcon.train.course.domain.CourseComment;
import com.supcon.train.course.domain.CourseLecturerComment;
import com.supcon.train.course.domain.CourseTaskComment;
import com.supcon.train.course.domain.vo.CourseCommentVo;
import com.supcon.train.course.domain.vo.CourseLecturerCommentVo;
import com.supcon.train.course.domain.vo.CourseTaskCommentVo;
import com.supcon.train.course.domain.vo.CourseTaskVo;
import com.supcon.train.course.domain.vo.CourseVo;
import com.supcon.train.course.mapper.CourseCommentMapper;
import com.supcon.train.course.mapper.CourseLecturerCommentMapper;
import com.supcon.train.course.mapper.CourseMapper;
import com.supcon.train.course.mapper.CourseTaskCommentMapper;
import com.supcon.train.course.mapper.CourseTaskMapper;
import com.supcon.train.course.service.ICourseCommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 课程评价Service业务逻辑层处理
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@RequiredArgsConstructor
@Service
public class CourseCommentServiceImpl implements ICourseCommentService {

    private final CourseCommentMapper courseCommentMapper;

    private final CourseTaskCommentMapper courseTaskCommentMapper;

    private final CourseLecturerCommentMapper courseLecturerCommentMapper;

    private final CourseMapper courseMapper;

    private final CourseTaskMapper courseTaskMapper;

    private final TeacherMapper teacherMapper;

    private final DecimalFormat df = new DecimalFormat("#0.00");

    /**
     * 设置课程评价属性
     */
    public void setCourseCommentAttribute(CourseComment courseComment, JSONObject jsonObject) {
        courseComment.setArrangeRate(jsonObject.getDouble("arrangeRate") != null ?
            jsonObject.getDouble("arrangeRate") : 0);
        courseComment.setServiceRate(jsonObject.getDouble("serviceRate") != null ?
            jsonObject.getDouble("serviceRate") : 0);
        courseComment.setMaterialsRate(jsonObject.getDouble("materialsRate") != null ?
            jsonObject.getDouble("materialsRate") : 0);
        courseComment.setSiteFacilityRate(jsonObject.getDouble("siteFacilityRate") != null ?
            jsonObject.getDouble("siteFacilityRate") : 0);
        courseComment.setTeachOrganizationRate(jsonObject.getDouble("teachOrganizationRate") != null ?
            jsonObject.getDouble("teachOrganizationRate") : 0);
        courseComment.setHelpfulRate(jsonObject.getDouble("helpfulRate") != null ?
            jsonObject.getDouble("helpfulRate") : 0);
        courseComment.setStrictRate(jsonObject.getDouble("strictRate") != null ?
            jsonObject.getDouble("strictRate") : 0);
        courseComment.setRecommendRate(jsonObject.getDouble("recommendRate") != null ?
            jsonObject.getDouble("recommendRate") : 0);
    }

    /**
     * 设置课程任务评价属性
     */
    public void setTaskCommentAttribute(CourseTaskComment courseTaskComment, JSONObject taskCommentObj) {
        courseTaskComment.setNecessityRate(taskCommentObj.getDouble("necessityRate") != null ?
            taskCommentObj.getDouble("necessityRate") : 0);
        courseTaskComment.setPertinenceRate(taskCommentObj.getDouble("pertinenceRate") != null ?
            taskCommentObj.getDouble("pertinenceRate") : 0);
        courseTaskComment.setProcessRate(taskCommentObj.getDouble("processRate") != null ?
            taskCommentObj.getDouble("processRate") : 0);
    }

    /**
     * 设置讲师评价属性
     */
    public void setLecturerCommentAttribute(CourseLecturerComment courseLecturerComment, JSONObject lecturerCommentObj) {
        courseLecturerComment.setKnowledgeRate(lecturerCommentObj.getDouble("knowledgeRate") != null ?
            lecturerCommentObj.getDouble("knowledgeRate") : 0);
        courseLecturerComment.setAttitudeRate(lecturerCommentObj.getDouble("attitudeRate") != null ?
            lecturerCommentObj.getDouble("attitudeRate") : 0);
        courseLecturerComment.setInteractionRate(lecturerCommentObj.getDouble("interactionRate") != null ?
            lecturerCommentObj.getDouble("interactionRate") : 0);
        courseLecturerComment.setFlexibleRate(lecturerCommentObj.getDouble("flexibleRate") != null ?
            lecturerCommentObj.getDouble("flexibleRate") : 0);
        courseLecturerComment.setExplainRate(lecturerCommentObj.getDouble("explainRate") != null ?
            lecturerCommentObj.getDouble("explainRate") : 0);
    }

    /**
     * 新增课程任务评价
     */
    public CourseTaskComment addCourseTaskComment(CourseComment courseComment, JSONObject taskCommentObj) {
        CourseTaskComment courseTaskComment = new CourseTaskComment();
        courseTaskComment.setCommentId(courseComment.getId());
        courseTaskComment.setTaskId(Convert.toLong(taskCommentObj.getStr("taskId")));
        courseTaskComment.setUserId(LoginHelper.getUserId());
        courseTaskComment.setCreateBy(LoginHelper.getUserId());
        courseTaskComment.setCreateTime(new Date());
        setTaskCommentAttribute(courseTaskComment, taskCommentObj);

        return courseTaskComment;
    }

    /**
     * 新增课程讲师评价
     */
    public CourseLecturerComment addCourseLecturerComment(Long courseId, Long lecturerId, CourseComment courseComment,
                                                          JSONObject lecturerCommentObj) {
        CourseLecturerComment courseLecturerComment = new CourseLecturerComment();
        courseLecturerComment.setCourseId(courseId);
        courseLecturerComment.setCommentId(courseComment.getId());
        courseLecturerComment.setLecturerId(lecturerId);
        courseLecturerComment.setUserId(LoginHelper.getUserId());
        courseLecturerComment.setCreateBy(LoginHelper.getUserId());
        courseLecturerComment.setCreateTime(new Date());
        setLecturerCommentAttribute(courseLecturerComment, lecturerCommentObj);

        return courseLecturerComment;
    }

    /**
     * 添加课程评价
     */
    @Override
    public Long addCourseComment(JSONObject jsonObject) {
        Long courseId = Convert.toLong(jsonObject.getStr("courseId"));

        CourseComment courseComment = new CourseComment();
        courseComment.setCourseId(courseId);
        courseComment.setUserId(LoginHelper.getUserId());
        courseComment.setCreateBy(LoginHelper.getUserId());
        courseComment.setCreateTime(new Date());
        setCourseCommentAttribute(courseComment, jsonObject);
        if (courseCommentMapper.addCourseComment(courseComment) > 0) {
            // 添加课程任务评价
            JSONArray taskCommentArray = jsonObject.getJSONArray("taskCommentArray");
            List<CourseTaskComment> taskCommentList = new ArrayList<>();
            for (int i = 0; i < taskCommentArray.size(); i++) {
                JSONObject taskCommentObj = taskCommentArray.getJSONObject(i);
                CourseTaskComment courseTaskComment = addCourseTaskComment(courseComment, taskCommentObj);
                taskCommentList.add(courseTaskComment);
            }
            courseTaskCommentMapper.insertBatch(taskCommentList);

            // 添加课程讲师评价
            JSONArray lecturerCommentArray = jsonObject.getJSONArray("lecturerCommentArray");
            List<CourseLecturerComment> lecturerCommentList = new ArrayList<>();
            for (int i = 0; i < lecturerCommentArray.size(); i++) {
                JSONObject lecturerCommentObj = lecturerCommentArray.getJSONObject(i);
                Long lecturerId = Convert.toLong(lecturerCommentObj.getStr("lecturerId"));
                if (lecturerId != null) {
                    CourseLecturerComment courseLecturerComment = addCourseLecturerComment(
                        courseId, lecturerId, courseComment, lecturerCommentObj);
                    lecturerCommentList.add(courseLecturerComment);
                }
            }
            if (!lecturerCommentList.isEmpty()) {
                courseLecturerCommentMapper.insertBatch(lecturerCommentList);
            }
        } else {
            return null;
        }

        return courseComment.getId();
    }

    /**
     * 查询个人课程评价
     * @param courseId 课程id
     */
    @Override
    public JSONObject queryCourseComment(Long courseId) {
        Long userId = LoginHelper.getUserId();
        List<CourseCommentVo> courseCommentVoList = courseCommentMapper.queryCourseComment(courseId, userId);
        if (courseCommentVoList.isEmpty()) {
            return new JSONObject();
        }
        CourseCommentVo courseCommentVo = courseCommentVoList.get(0);
        JSONObject resultObj = courseCommentVo.getJSONData();
        // 课程评价综合评分
        Double courseCompRate = (courseCommentVo.getArrangeRate() + courseCommentVo.getServiceRate() +
            courseCommentVo.getMaterialsRate() + courseCommentVo.getSiteFacilityRate() +
            courseCommentVo.getTeachOrganizationRate() + courseCommentVo.getHelpfulRate() +
            courseCommentVo.getStrictRate() + courseCommentVo.getRecommendRate()) / 8;
        resultObj.putOpt("courseCompRate", courseCompRate);
        List<CourseTaskCommentVo> courseTaskCommentVoList =
            courseTaskCommentMapper.queryCourseTaskComment(courseCommentVo.getId(), userId);
        JSONArray taskCommentArray = new JSONArray();
        if (courseTaskCommentVoList != null && !courseTaskCommentVoList.isEmpty()) {
            for (CourseTaskCommentVo courseTaskCommentVo : courseTaskCommentVoList) {
                JSONObject taskCommentObj = courseTaskCommentVo.getJSONData();
                // 课程任务评价综合评分
                Double taskCompRate = (courseTaskCommentVo.getNecessityRate() + courseTaskCommentVo.getPertinenceRate() +
                    courseTaskCommentVo.getProcessRate()) / 3;
                taskCommentObj.putOpt("taskCompRate", taskCompRate);
                taskCommentArray.add(taskCommentObj);
            }
        }
        resultObj.putOpt("taskCommentArray", taskCommentArray);
        List<CourseLecturerCommentVo> courseLecturerCommentVoList =
            courseLecturerCommentMapper.queryCourseLecturerComment(courseId, courseCommentVo.getId(), userId);
        if (!courseLecturerCommentVoList.isEmpty()) {
            JSONArray lecturerCommentArray = new JSONArray();
            for (CourseLecturerCommentVo courseLecturerCommentVo : courseLecturerCommentVoList) {
                JSONObject lecturerCommentObj = courseLecturerCommentVo.getJSONData();
                // 讲师评价综合评分
                Double lecturerCompRate = (courseLecturerCommentVo.getKnowledgeRate() +
                    courseLecturerCommentVo.getAttitudeRate() + courseLecturerCommentVo.getInteractionRate() +
                    courseLecturerCommentVo.getFlexibleRate() + courseLecturerCommentVo.getExplainRate()) / 5;
                lecturerCommentObj.putOpt("lecturerCompRate", lecturerCompRate);
                lecturerCommentArray.add(lecturerCommentObj);
            }
            resultObj.putOpt("lecturerCommentArray", lecturerCommentArray);
        } else {
            resultObj.putOpt("lecturerCommentArray", new JSONArray());
        }

        return resultObj;
    }

    /**
     * 查询课程评价综合数据
     * @param courseId 课程id
     */
    @Override
    public JSONObject queryCourseCommentRate(Long courseId) {
        JSONObject resultObj = new JSONObject();
        CourseVo courseVo = courseMapper.selectCourseById(courseId);
        // 培训管理综合评价
        List<CourseCommentVo> courseCommentVoList = courseCommentMapper.queryCourseComment(courseId, null);
        if (courseCommentVoList.isEmpty()) {
            return new JSONObject();
        }
        double courseCompRate = 0;
        for (CourseCommentVo courseCommentVo : courseCommentVoList) {
            double courseCommentRate = (courseCommentVo.getArrangeRate() + courseCommentVo.getServiceRate() +
                courseCommentVo.getMaterialsRate() + courseCommentVo.getSiteFacilityRate() +
                courseCommentVo.getTeachOrganizationRate() + courseCommentVo.getHelpfulRate() +
                courseCommentVo.getStrictRate() + courseCommentVo.getRecommendRate()) / 8;
            courseCompRate += courseCommentRate;
        }
        resultObj.putOpt("courseCompRate", df.format(courseCompRate / courseCommentVoList.size()));
        // 课程内容综合评价
        List<CourseTaskCommentVo> courseTaskCommentVoList = courseTaskCommentMapper.queryAllCourseTaskComment(courseId);
        double taskCompRate = 0;
        if (!courseTaskCommentVoList.isEmpty()) {
            for (CourseTaskCommentVo taskCommentVo : courseTaskCommentVoList) {
                double taskCommentRate = (taskCommentVo.getNecessityRate() +
                    taskCommentVo.getPertinenceRate() + taskCommentVo.getProcessRate()) / 3;
                taskCompRate += taskCommentRate;
            }
            resultObj.putOpt("taskCompRate", df.format(taskCompRate / courseTaskCommentVoList.size()));
        } else {
            resultObj.putOpt("taskCompRate", 0d);
        }
        // 课程内容雷达图
        List<Map<String, Object>> taskRadarList = courseTaskCommentMapper.queryCourseTaskRadar(courseId);
        if (taskRadarList != null && !taskRadarList.isEmpty()) {
            JSONArray taskRadarArray = new JSONArray();
            for (Map<String, Object> map : taskRadarList) {
                JSONObject taskRadar = new JSONObject();
                Long taskId = Convert.toLong(map.get("taskId"));
                CourseTaskVo courseTaskVo = courseTaskMapper.selectCourseTaskById(taskId);
                taskRadar.putOpt("taskId", taskId);
                taskRadar.putOpt("taskName", courseTaskVo.getName());
                taskRadar.putOpt("necessityRate",
                    df.format(Convert.toDouble(map.get("sumNecessity")) / Convert.toLong(map.get("total"))));
                taskRadar.putOpt("pertinenceRate",
                    df.format(Convert.toDouble(map.get("sumPertinenceRate")) / Convert.toLong(map.get("total"))));
                taskRadar.putOpt("processRate",
                    df.format(Convert.toDouble(map.get("sumProcessRate")) / Convert.toLong(map.get("total"))));
                taskRadarArray.add(taskRadar);
            }
            resultObj.putOpt("taskRadar", taskRadarArray);
        } else {
            resultObj.putOpt("taskRadar", new JSONArray());
        }
        // 任课教师综合评价
        double lecturerCompRate = 0;
        if (StringUtils.isNotBlank(courseVo.getLecturerId())) {
            List<String> lecturerIdList = Arrays.stream(courseVo.getLecturerId().split(",")).toList();
            List<Map<String, Object>> lecturerRadarList =
                courseLecturerCommentMapper.queryCourseLecturerRadar(courseId, lecturerIdList);
            if (lecturerRadarList != null && !lecturerRadarList.isEmpty()) {
                JSONArray lecturerRadarArray = new JSONArray();
                for (Map<String, Object> map : lecturerRadarList) {
                    JSONObject lecturerRadar = new JSONObject();
                    Long lecturerId = Convert.toLong(map.get("lecturerId"));
                    Long total = Convert.toLong(map.get("total"), 1L);
                    double sumKnowledgeRate = Convert.toDouble(map.get("sumKnowledgeRate"), 0d);
                    double sumAttitudeRate = Convert.toDouble(map.get("sumAttitudeRate"), 0d);
                    double sumInteractionRate = Convert.toDouble(map.get("sumInteractionRate"), 0d);
                    double sumFlexibleRate = Convert.toDouble(map.get("sumFlexibleRate"), 0d);
                    double sumExplainRate = Convert.toDouble(map.get("sumExplainRate"), 0d);
                    lecturerCompRate += (sumKnowledgeRate + sumAttitudeRate + sumInteractionRate + sumFlexibleRate +
                        sumExplainRate) / total / 5;
                    TeacherVo teacherVo = teacherMapper.selectTeacherVoById(lecturerId);
                    lecturerRadar.putOpt("lecturerId", lecturerId);
                    lecturerRadar.putOpt("lecturerName", teacherVo.getTeacherName());
                    lecturerRadar.putOpt("knowledgeRate",
                        df.format(sumKnowledgeRate / total));
                    lecturerRadar.putOpt("attitudeRate",
                        df.format(sumAttitudeRate / total));
                    lecturerRadar.putOpt("interactionRate",
                        df.format(sumInteractionRate / total));
                    lecturerRadar.putOpt("flexibleRate",
                        df.format(sumFlexibleRate / total));
                    lecturerRadar.putOpt("explainRate",
                        df.format(sumExplainRate / total));
                    lecturerRadarArray.add(lecturerRadar);
                }
                resultObj.putOpt("lecturerCompRate", df.format(lecturerCompRate / lecturerIdList.size()));
                resultObj.putOpt("lecturerRadarArray", lecturerRadarArray);
            }
        }
        // 讲师id为空或没有讲师评价记录
        if (!resultObj.containsKey("lecturerCompRate")) {
            resultObj.putOpt("lecturerCompRate", 0d);
            resultObj.putOpt("lecturerRadar", new JSONArray());
        }
        // 总体综合评价
        resultObj.putOpt("overallRate", df.format((resultObj.getDouble("courseCompRate") +
            resultObj.getDouble("taskCompRate") + resultObj.getDouble("lecturerCompRate")) / 3));

        return resultObj;
    }

    /**
     * 修改课程评价
     */
    @Override
    public Boolean updateCourseComment(JSONObject jsonObject) {
        // 课程评价
        CourseComment courseComment = courseCommentMapper.selectById(jsonObject.getStr("id"));
        setCourseCommentAttribute(courseComment, jsonObject);
        courseCommentMapper.updateById(courseComment);
        // 课程任务评价
        JSONArray taskCommentArray = jsonObject.getJSONArray("taskCommentArray");
        if (taskCommentArray != null && !taskCommentArray.isEmpty()) {
            List<CourseTaskComment> addTaskCommentList = new ArrayList<>();
            List<CourseTaskComment> updateTaskCommentList = new ArrayList<>();
            for (int i = 0; i < taskCommentArray.size(); i++) {
                JSONObject taskCommentObj = taskCommentArray.getJSONObject(i);
                if (StringUtils.isNotBlank(taskCommentObj.getStr("id"))) {
                    CourseTaskComment courseTaskComment =
                        courseTaskCommentMapper.selectById(taskCommentObj.getStr("id"));
                    setTaskCommentAttribute(courseTaskComment, taskCommentObj);
                    updateTaskCommentList.add(courseTaskComment);
                } else {
                    CourseTaskComment courseTaskComment = addCourseTaskComment(courseComment, taskCommentObj);
                    addTaskCommentList.add(courseTaskComment);
                }
            }
            if (!addTaskCommentList.isEmpty()) {
                courseTaskCommentMapper.insertBatch(addTaskCommentList);
            }
            if (!updateTaskCommentList.isEmpty()) {
                courseTaskCommentMapper.updateBatchById(updateTaskCommentList);
            }
        }
        // 讲师评价
        JSONArray lecturerCommentArray = jsonObject.getJSONArray("lecturerCommentArray");
        if (lecturerCommentArray != null && !lecturerCommentArray.isEmpty()) {
            List<CourseLecturerComment> addLecturerCommentList = new ArrayList<>();
            List<CourseLecturerComment> updateLecturerCommentList = new ArrayList<>();
            for (int i = 0; i < lecturerCommentArray.size(); i++) {
                JSONObject lecturerObj = lecturerCommentArray.getJSONObject(i);
                if (StringUtils.isNotBlank(lecturerObj.getStr("id"))) {
                    CourseLecturerComment lecturerComment =
                        courseLecturerCommentMapper.selectById(lecturerObj.getStr("id"));
                    setLecturerCommentAttribute(lecturerComment, lecturerObj);
                    updateLecturerCommentList.add(lecturerComment);
                } else {
                    CourseLecturerComment courseLecturerComment = addCourseLecturerComment(
                        courseComment.getCourseId(), Convert.toLong(lecturerObj.getStr("lecturerId")),
                        courseComment, lecturerObj);
                    addLecturerCommentList.add(courseLecturerComment);
                }
            }
            if (!addLecturerCommentList.isEmpty()) {
                courseLecturerCommentMapper.insertBatch(addLecturerCommentList);
            }
            if (!updateLecturerCommentList.isEmpty()) {
                courseLecturerCommentMapper.updateBatchById(updateLecturerCommentList);
            }
        }

        return true;
    }

    /**
     * 删除课程评价
     */
    @Override
    public Boolean deleteCourseComment(JSONObject jsonObject) {
        boolean flag1 = true;
        if (StringUtils.isNotBlank(jsonObject.getStr("courseCommentId"))) {
            flag1 = courseCommentMapper.deleteById(jsonObject.getStr("courseCommentId")) > 0;
        }
        boolean flag2 = true;
        if (jsonObject.getJSONArray("taskCommentIds") != null &&
            !jsonObject.getJSONArray("taskCommentIds").isEmpty()) {
            flag2 = courseTaskCommentMapper.deleteByIds(jsonObject.getJSONArray("taskCommentIds")) > 0;
        }
        boolean flag3 = true;
        if (jsonObject.getJSONArray("lecturerCommentIds") != null &&
            !jsonObject.getJSONArray("lecturerCommentIds").isEmpty()) {
            flag3 = courseLecturerCommentMapper.deleteByIds(jsonObject.getJSONArray("lecturerCommentIds")) > 0;
        }

        return flag1 && flag2 && flag3;
    }
}
