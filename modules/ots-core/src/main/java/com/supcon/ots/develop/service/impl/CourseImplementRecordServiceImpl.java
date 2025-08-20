package com.supcon.ots.develop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.oss.core.OssClient;
import com.supcon.common.oss.factory.OssFactory;
import com.supcon.ots.develop.constants.CourseImplStatus;
import com.supcon.ots.develop.constants.ProjectBasicInfoStatus;
import com.supcon.ots.develop.domain.*;
import com.supcon.ots.develop.domain.bo.CourseImplementRecordBo;
import com.supcon.ots.develop.domain.bo.TeacherClassHourSaveBo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordDetailVo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordVo;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import com.supcon.ots.develop.mapper.*;
import com.supcon.ots.develop.service.ICourseImplementRecordService;
import com.supcon.ots.plan.constants.ChangeType;
import com.supcon.ots.plan.domain.ImplementChange;
import com.supcon.ots.plan.domain.ProjectInfo;
import com.supcon.ots.plan.mapper.ImplementChangeMapper;
import com.supcon.ots.plan.mapper.ProjectInfoMapper;
import com.supcon.system.domain.SysOss;
import com.supcon.system.domain.SysUser;
import com.supcon.system.domain.vo.SysOssUploadVo;
import com.supcon.system.domain.vo.SysOssVo;
import com.supcon.system.mapper.SysOssMapper;
import com.supcon.system.mapper.SysUserMapper;
import com.supcon.system.service.ISysOssService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 课程实施记录Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@RequiredArgsConstructor
@Service
public class CourseImplementRecordServiceImpl implements ICourseImplementRecordService {

    private final CourseImplementRecordMapper baseMapper;

    private final StudentTranscriptMapper studentTranscriptMapper;

    private final TeacherClassHourMapper teacherClassHourMapper;

    private final ProjectAssessmentReportMapper projectAssessmentReportMapper;

    private final TeacherAssessmentReportMapper teacherAssessmentReportMapper;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    private final ProjectInfoMapper projectInfoMapper;

    private final CourseQuestionnaireMapper courseQuestionnaireMapper;

    private final QuestionnaireTeacherMapper questionnaireTeacherMapper;

    private final ISysOssService ossService;

    private final SysOssMapper ossMapper;

    private final SysUserMapper sysUserMapper;

    private final ImplementChangeMapper implementChangeMapper;

    /**
     * 上传培训签到表
     *
     * @param implementRecordId 课程实施记录id
     * @param file              培训签到表ossId串
     * @return 是否上传成功
     */
    @Override
    public SysOssUploadVo uploadTrainingSignInSheet(Long implementRecordId, MultipartFile file) {

        SysOssVo oss = ossService.upload(file, "");

        CourseImplementRecord courseImplementRecord = baseMapper.selectById(implementRecordId);
        if (StringUtils.isBlank(courseImplementRecord.getSignInSheet())) {
            courseImplementRecord.setSignInSheet(oss.getOssId().toString());
        } else {
            courseImplementRecord.setSignInSheet(courseImplementRecord.getSignInSheet() + "," + oss.getOssId());
        }

        baseMapper.updateById(courseImplementRecord);


        SysOssUploadVo uploadVo = new SysOssUploadVo();
        uploadVo.setUrl(oss.getUrl());
        uploadVo.setFileName(oss.getOriginalName());
        uploadVo.setOssId(oss.getOssId().toString());
        return uploadVo;
    }

    /**
     * @param implementRecordId 课程实施记录id
     * @param file    培训照片表ossId串
     * @return
     */
    @Override
    public SysOssUploadVo uploadTrainingPhotos(Long implementRecordId, MultipartFile file) {
        SysOssVo oss = ossService.upload(file, "");

        CourseImplementRecord courseImplementRecord = baseMapper.selectById(implementRecordId);
        if (StringUtils.isBlank(courseImplementRecord.getTrainingPhotos())) {
            courseImplementRecord.setTrainingPhotos(oss.getOssId().toString());
        } else {
            courseImplementRecord.setTrainingPhotos(courseImplementRecord.getTrainingPhotos() + "," + oss.getOssId());
        }

        baseMapper.updateById(courseImplementRecord);


        SysOssUploadVo uploadVo = new SysOssUploadVo();
        uploadVo.setUrl(oss.getUrl());
        uploadVo.setFileName(oss.getOriginalName());
        uploadVo.setOssId(oss.getOssId().toString());
        return uploadVo;
    }

    /**
     * 查询课程实施记录详情信息
     *
     * @param courseImplementRecordBo courseImplementRecordBo
     * @return
     */
    @Override
    public CourseImplementRecordVo queryCourseImplementRecordInfo(CourseImplementRecordBo courseImplementRecordBo) {
        return baseMapper.selectCourseImplementRecordInfo(courseImplementRecordBo);
    }

    /**
     * 查询课程列表
     *
     * @param projectId 项目id
     * @return
     */
    @Override
    public List<ProjectCoursesVo> queryProjectCourses(Long projectId) {
        return baseMapper.selectCourseList(projectId);
    }

    /**
     * 获取培训签到表
     *
     * @param implementRecordId 实施记录id
     * @return oss对象存储主键串
     */
    @Override
    public List<SysOssVo> getSignInSheet(Long implementRecordId) {
        String signInSheet = baseMapper.selectVoById(implementRecordId).getSignInSheet();

        if (StringUtils.isBlank(signInSheet)) {
            return null;
        }
        List<Long> ossIds = Arrays.stream(signInSheet.split(",")).map(Long::parseLong).toList();
        return ossService.listByIds(ossIds);
    }

    /**
     * 查询已实施的记录
     *
     * @param projectId
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<CourseImplementRecordDetailVo> queryPageList(Long projectId, PageQuery pageQuery) {
        IPage<CourseImplementRecordDetailVo> page = baseMapper.selectInfoVoPage(pageQuery.build(), projectId);
        return TableDataInfo.build(page);
    }

    /**
     * 获取培训照片
     *
     * @param implementRecordId 实施记录id
     * @return oss对象存储主键串
     */
    @Override
    public List<SysOssVo> TrainingPhotos(Long implementRecordId) {
        String trainingPhotos = baseMapper.selectVoById(implementRecordId).getTrainingPhotos();

        if (StringUtils.isBlank(trainingPhotos)) {
            return null;
        }
        List<Long> ossIds = Arrays.stream(trainingPhotos.split(",")).map(Long::parseLong).toList();
        return ossService.listByIds(ossIds);
    }

    /**
     * 保存讲师课时
     *
     * @param bos
     * @return
     */
    @Override
    public Boolean saveTeacherClassHour(Long projectId, Long courseId, List<TeacherClassHourSaveBo> bos) {

        List<Long> oldTeacherIds = teacherClassHourMapper.selectList(
            Wrappers.<TeacherClassHour>lambdaQuery()
                .in(TeacherClassHour::getTeacherClassHourId, bos.stream().map(TeacherClassHourSaveBo::getTeacherClassHourId).toList())
        ).stream().map(TeacherClassHour::getTeacherId).toList();
        List<Long> newTeacherIds = bos.stream().map(TeacherClassHourSaveBo::getTeacherId).toList();

        if (!oldTeacherIds.stream().sorted().toList().equals(newTeacherIds.stream().sorted().toList())) {
            //修改问卷绑定的讲师
            CourseQuestionnaire courseQuestionnaire = courseQuestionnaireMapper.selectOne(
                Wrappers.<CourseQuestionnaire>lambdaQuery()
                    .eq(CourseQuestionnaire::getProjectId, projectId)
                    .eq(CourseQuestionnaire::getCourseId, courseId)
            );
            Long questionnaireId = courseQuestionnaire.getQuestionnaireId();
            questionnaireTeacherMapper.delete(
                Wrappers.<QuestionnaireTeacher>lambdaQuery()
                    .eq(QuestionnaireTeacher::getQuestionnaireId, questionnaireId)
                    .in(QuestionnaireTeacher::getTeacherId, oldTeacherIds)
            );

            List<QuestionnaireTeacher> questionnaireTeachers = newTeacherIds.stream().map(teacherId -> {
                QuestionnaireTeacher questionnaireTeacher = new QuestionnaireTeacher();
                questionnaireTeacher.setQuestionnaireId(questionnaireTeacher.getQuestionnaireId());
                questionnaireTeacher.setTeacherId(teacherId);
                return questionnaireTeacher;
            }).toList();
            questionnaireTeacherMapper.insertBatch(questionnaireTeachers);

            //保存变更信息
            List<Long> userIds = Stream.concat(newTeacherIds.stream(), oldTeacherIds.stream()).distinct().toList();
            List<SysUser> sysUsers = sysUserMapper.selectBatchIds(userIds);

            String oldTeacherNames = sysUsers.stream().filter(user -> oldTeacherIds.contains(user.getUserId())).map(String::valueOf).collect(Collectors.joining(","));
            String newTeacherNames = sysUsers.stream().filter(user -> newTeacherIds.contains(user.getUserId())).map(String::valueOf).collect(Collectors.joining(","));

            ProjectInfo projectInfo = projectInfoMapper.selectOne(
                Wrappers.<ProjectInfo>lambdaQuery()
                    .apply("project_id = (select yp_project_id from ots_project_basic_info where project_id = {0} and del_flag = '0')", projectId)
            );

            ImplementChange implementChange = new ImplementChange();
            implementChange.setProjectId(projectInfo.getProjectId());
            implementChange.setChangeType(ChangeType.TEACHER_CHANGE);
            implementChange.setChangeBefore(oldTeacherNames);
            implementChange.setChangeAfter(newTeacherNames);
            implementChange.setBeforeObjectId(oldTeacherIds.stream().map(String::valueOf).collect(Collectors.joining(",")));
            implementChange.setAfterObjectId(newTeacherIds.stream().map(String::valueOf).collect(Collectors.joining(",")));
            implementChangeMapper.insert(implementChange);
        }

        List<TeacherClassHour> teacherClassHours = bos.stream().map(e -> BeanUtil.copyProperties(e, TeacherClassHour.class)).toList();
        return teacherClassHourMapper.updateBatchById(teacherClassHours);
    }

    /**
     * 提交实施记录
     *
     * @param implementRecordId 实施记录id
     * @return
     */
    @Override
    public Boolean submitImplRecord(Long implementRecordId) {

        CourseImplementRecord courseImplementRecord = baseMapper.selectById(implementRecordId);

        if (CourseImplStatus.IMPLEMENTED.equals(courseImplementRecord.getStatus())) {
            throw new BaseException("实施记录已提交，请勿重复提交");
        }

        //校验签到表是否为空
        if (StringUtils.isBlank(courseImplementRecord.getSignInSheet())) {
            throw new BaseException("签到表为空，无法提交");
        }

        List<StudentTranscript> studentTranscripts = studentTranscriptMapper.selectList(
            Wrappers.<StudentTranscript>lambdaQuery()
                .eq(StudentTranscript::getImplementRecordId, implementRecordId)
        );

        if (studentTranscripts.stream().anyMatch(e -> Objects.isNull(e.getScores()))) {
            throw new BaseException("学员成绩未填写，无法提交");
        }

        List<TeacherClassHour> teacherClassHours = teacherClassHourMapper.selectList(
            Wrappers.<TeacherClassHour>lambdaQuery()
                .eq(TeacherClassHour::getImplementRecordId, implementRecordId)
        );
        if (teacherClassHours.stream().anyMatch(e -> Objects.isNull(e.getClassHour()))) {
            throw new BaseException("讲师课时未填写，无法提交");
        }

        //修改项目实施状态为已实施
        baseMapper.update(null,
            Wrappers.<CourseImplementRecord>lambdaUpdate()
                .set(CourseImplementRecord::getStatus, CourseImplStatus.IMPLEMENTED)
                .eq(CourseImplementRecord::getImplementRecordId, implementRecordId)
        );

        Long projectId = courseImplementRecord.getProjectId();
        ProjectInfo projectInfo = projectInfoMapper.selectOne(
            Wrappers.<ProjectInfo>lambdaQuery()
                .apply("project_id = (select yp_project_id from ots_project_basic_info where project_id = {0} and del_flag = '0')", projectId)
        );

        //上课总次数
        Long totalCourses = projectInfo.getTotalBatches() * projectInfo.getTeachNumber();

        //已实施的课次
        Long count = baseMapper.selectCount(
            Wrappers.<CourseImplementRecord>lambdaQuery()
                .eq(CourseImplementRecord::getProjectId, projectId)
                .eq(CourseImplementRecord::getStatus, CourseImplStatus.IMPLEMENTED)
        );

        //修改项目状态为待归档  生成项目评估报告
        if (totalCourses.equals(count)) {
            projectBasicInfoMapper.update(null,
                Wrappers.<ProjectBasicInfo>lambdaUpdate()
                    .set(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.PROJECT_TO_BE_ARCHIVE)
                    .eq(ProjectBasicInfo::getProjectId, projectId)
            );

            ProjectAssessmentReport projectAssessmentReport = new ProjectAssessmentReport();
            projectAssessmentReport.setProjectId(projectId);
            projectAssessmentReportMapper.insert(projectAssessmentReport);

            List<Long> teacherIds = teacherClassHourMapper.selectList(
                Wrappers.<TeacherClassHour>lambdaQuery()
                    .apply("implement_record_id in (select implement_record_id from ots_course_implement_record where project_id = {0})", implementRecordId)
            ).stream().map(TeacherClassHour::getTeacherId).distinct().toList();

            List<TeacherAssessmentReport> teacherAssessmentReports = teacherIds.stream().map(teacherId -> {
                TeacherAssessmentReport teacherAssessmentReport = new TeacherAssessmentReport();
                teacherAssessmentReport.setTeacherId(teacherId);
                teacherAssessmentReport.setProjectId(projectId);
                teacherAssessmentReport.setProjectAssessmentReportId(projectAssessmentReport.getProjectAssessmentReportId());
                return teacherAssessmentReport;
            }).toList();

            teacherAssessmentReportMapper.insertBatch(teacherAssessmentReports);
        }


        return true;
    }

    /**
     * 删除签到表
     *
     * @param implementRecordId
     * @param ossIds
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteSignInSheet(Long implementRecordId, Long[] ossIds) {

        CourseImplementRecord courseImplementRecord = baseMapper.selectById(implementRecordId);
        String signInSheet = courseImplementRecord.getSignInSheet();
        if (StringUtils.isBlank(signInSheet)) {
            return 0;
        }

        List<Long> signSheet = new ArrayList<>(Arrays.stream(signInSheet.split(",")).map(Long::parseLong).toList());

        List<Long> ossIdList = new ArrayList<>(Arrays.asList(ossIds));

        List<SysOss> list = ossMapper.selectBatchIds(ossIdList);
        for (SysOss sysOss : list) {
            OssClient storage = OssFactory.instance(sysOss.getService());
            storage.delete(sysOss.getUrl());
        }

        signSheet.removeAll(ossIdList);
        String collect = signSheet.stream().map(String::valueOf).collect(Collectors.joining(","));
        courseImplementRecord.setSignInSheet(collect);

        return baseMapper.updateById(courseImplementRecord);
    }

    @Override
    public int deleteTrainingPhotos(Long implementRecordId, Long[] ossIds) {
        CourseImplementRecord courseImplementRecord = baseMapper.selectById(implementRecordId);
        String trainingPhotos = courseImplementRecord.getTrainingPhotos();
        if (StringUtils.isBlank(trainingPhotos)) {
            return 0;
        }

        List<Long> trainingPhoto = new ArrayList<>(Arrays.stream(trainingPhotos.split(",")).map(Long::parseLong).toList());

        List<Long> ossIdList = new ArrayList<>(Arrays.asList(ossIds));

        List<SysOss> list = ossMapper.selectBatchIds(ossIdList);
        for (SysOss sysOss : list) {
            OssClient storage = OssFactory.instance(sysOss.getService());
            storage.delete(sysOss.getUrl());
        }

        trainingPhoto.removeAll(ossIdList);
        String collect = trainingPhoto.stream().map(String::valueOf).collect(Collectors.joining(","));
        courseImplementRecord.setTrainingPhotos(collect);

        return baseMapper.updateById(courseImplementRecord);
    }
}
