package com.supcon.ots.develop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.mail.utils.MailUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.develop.constants.ApprovalType;
import com.supcon.ots.develop.constants.ProjectBasicInfoStatus;
import com.supcon.ots.develop.domain.*;
import com.supcon.ots.develop.domain.bo.ProjectImplementQueryBo;
import com.supcon.ots.develop.domain.vo.*;
import com.supcon.ots.develop.mapper.*;
import com.supcon.ots.develop.service.IProjectManagementService;
import com.supcon.ots.plan.domain.YearlyPlan;
import com.supcon.ots.plan.mapper.YearlyPlanMapper;
import com.supcon.system.domain.SysDictData;
import com.supcon.system.domain.vo.SysDictDataVo;
import com.supcon.system.mapper.SysDictDataMapper;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 项目管理Service业务层处理
 * @author 3362
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectManagementService implements IProjectManagementService {

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    private final SysDictDataMapper sysDictDataMapper;

    private final CourseOverviewMapper courseOverviewMapper;

    private final CourseInspectionMapper courseInspectionMapper;

    private final CourseImplementRecordMapper courseImplementRecordMapper;

    private final StudentTranscriptMapper studentTranscriptMapper;

    private final YearlyPlanMapper yearlyPlanMapper;

    private final TeacherClassHourMapper teacherClassHourMapper;

    /**
     * 获取待审批项目列表
     *
     * @param projectName
     * @param approvalType
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<ApprovalProjectVo> queryPendingApprovalProjects(String projectName, String approvalType, PageQuery pageQuery) {

        //构建查询条件
        LambdaQueryWrapper<ProjectBasicInfo> lqw = Wrappers.<ProjectBasicInfo>lambdaQuery()
            .eq(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.OUTLINE_TO_BE_APPROVAL)
            .like(StringUtils.isNotBlank(projectName), ProjectBasicInfo::getProjectName, projectName);
        //TODO 根据审批类型进行筛选

        //分页查询待审批项目
        IPage<ApprovalProjectVo> page = projectBasicInfoMapper.selectApprovalProjectVoPage(pageQuery.build(), lqw);
        page.setRecords(page.getRecords().stream().peek(projectVo -> projectVo.setApprovalType(ApprovalType.PROJECT_OUTLINE)).toList());
        return TableDataInfo.build(page);
    }

    /**
     * 查询待审批项目详情
     *
     * @param projectId 项目id
     * @return
     */
    @Override
    public ApprovalProjectInfoVo queryApprovalInfoByPjId(Long projectId) {
        ApprovalProjectInfoVo approvalProjectInfoVo = projectBasicInfoMapper.selectApprovalProjectByPjId(projectId);
        approvalProjectInfoVo.setApprover(LoginHelper.getUserId());
        approvalProjectInfoVo.setApproverName(LoginHelper.getUsername());
        return approvalProjectInfoVo;
    }

    /**
     * 查询待实施项目列表
     *
     * @param projectName 项目名
     * @param subjects    专业
     * @param pageQuery   分页参数
     * @return
     */
    @Override
    public TableDataInfo<ImplementProjectVo> queryImplementProjects(String projectName, List<String> subjects, PageQuery pageQuery) {
        //构建查询条件
        LambdaQueryWrapper<ProjectBasicInfo> lqw = Wrappers.<ProjectBasicInfo>lambdaQuery()
            .like(StringUtils.isNotBlank(projectName), ProjectBasicInfo::getProjectName, projectName)
            .in(CollUtil.isNotEmpty(subjects), ProjectBasicInfo::getSubject, subjects);
        IPage<ImplementProjectVo> page = projectBasicInfoMapper.selectImplementProjectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    /**
     * 查询项目实施详情
     *
     * @param projectId 项目id
     * @param bo        项目实施查询bo
     * @return
     */
    @Override
    public ImplementProjectInfoVo queryImplementProjectInfo(Long projectId, ProjectImplementQueryBo bo) {

        //查询待实施项目的基础信息
        ImplementProjectInfoVo implementProjectInfoVo = projectBasicInfoMapper.selectImplementProjectInfoVo(projectId, bo);

        if (Objects.isNull(implementProjectInfoVo)) {
            throw new BaseException("实施记录不存在");
        }

        //获取学员列表信息
        List<StudentInfoVo> studentInfoVos = getStudentInfoVos(implementProjectInfoVo.getEntryUser());

        implementProjectInfoVo.setStudents(studentInfoVos);
        return implementProjectInfoVo;
    }

    /**
     * 获取学员列表信息
     * @param entryUser  报名用户id串
     * @return
     */
    private List<StudentInfoVo> getStudentInfoVos(String entryUser) {
        if (Objects.isNull(entryUser)) {
            return null;
        }
        //获取学员的id
        List<Long> userIds = Arrays.stream(entryUser.split(",")).map(Long::parseLong).toList();

        //查询学员基础信息
        List<StudentInfoVo> studentInfoVos = new ArrayList<>(userIds.size());

        if (CollUtil.isNotEmpty(userIds)) {
            studentInfoVos = projectBasicInfoMapper.selectStudentsInfo(userIds);
        }
        return studentInfoVos;
    }

    /**
     * 查询待实施项目的实施批次、实施月份、授课批次等
     * @param projectId 项目id
     * @return
     */
    @Override
    public List<ImplementVarVo> queryImplementVar(Long projectId) {
        return projectBasicInfoMapper.selectImplementVar(projectId).stream().sorted(Comparator.comparing(ImplementVarVo::getImplMonth)).toList();
    }

    /**
     * 发布项目实施通知
     *
     * @param projectImplementId 项目实施ID
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean publishProjectImplementNotice(Long projectImplementId, Long courseId, Long projectId) {

        Long count = courseImplementRecordMapper.selectCount(
            Wrappers.<CourseImplementRecord>lambdaQuery()
                .eq(CourseImplementRecord::getProjectId, projectId)
                .eq(CourseImplementRecord::getProjectImplementId, projectImplementId)
        );
        if (count > 0) {
            throw new BaseException("当前课程已发布实施");
        }

        //查询项目实施详情数据
        ImplementProjectDetailVo vo = projectBasicInfoMapper.selectImplementProjectInfoVoById(projectImplementId);

        //年度计划
        YearlyPlan yearlyPlan = yearlyPlanMapper.selectOne(
            Wrappers.<YearlyPlan>lambdaQuery()
                .apply("plan_id = (select yearly_plan_id from ots_project_info where project_id = {0})", vo.getProjectId())
        );

        //查询课程概述
        CourseOverviewVo courseOverviewVo = courseOverviewMapper.selectDetailVoById(courseId);

        String teachers = courseOverviewVo.getTeachers();
        //生成项目实施记录
        CourseImplementRecord courseImplementRecord = new CourseImplementRecord();
        BeanUtil.copyProperties(vo, courseImplementRecord);
        courseImplementRecord.setProjectId(projectId);
        courseImplementRecord.setCourseId(courseId);
        courseImplementRecord.setTrainingDate(vo.getImplDate());
        courseImplementRecord.setTeachers(teachers);
        courseImplementRecord.setCourseHour(courseOverviewVo.getClassHour());
        courseImplementRecordMapper.insert(courseImplementRecord);

        //生成讲师课时记录
        if (Objects.nonNull(teachers)) {
            List<Long> teacherIds = Arrays.stream(teachers.split(",")).map(Long::parseLong).toList();
            List<TeacherClassHour> teacherClassHours = teacherIds.stream().map(teacherId -> {
                TeacherClassHour teacherClassHour = new TeacherClassHour();
                teacherClassHour.setTeacherId(teacherId);
                teacherClassHour.setImplementRecordId(courseImplementRecord.getImplementRecordId());
                return teacherClassHour;
            }).toList();
            teacherClassHourMapper.insertBatch(teacherClassHours);
        }

        //生成学员成绩表
        String[] studentIds = vo.getEntryUser().split(",");
        List<StudentTranscript> studentTranscripts = Arrays.stream(studentIds).map(studentId -> {
            StudentTranscript studentTranscript = new StudentTranscript();
            studentTranscript.setStudentId(Long.valueOf(studentId));
            studentTranscript.setImplementRecordId(courseImplementRecord.getImplementRecordId());
            return studentTranscript;
        }).toList();
        studentTranscriptMapper.insertBatch(studentTranscripts);

        //生成课程审查数据
        CourseInspection courseInspection = new CourseInspection();
        BeanUtil.copyProperties(vo, courseInspection);
        courseInspection.setCourseOverviewId(courseId);
        courseInspection.setWeek(DateUtil.dayOfWeekEnum(courseInspection.getImplDate()).toChinese());
        courseInspection.setYear(yearlyPlan.getPlanYear());
        courseInspectionMapper.insert(courseInspection);

        //填充项目基础信息中的授课地点
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectId);
        String teachingLocation = projectBasicInfo.getTeachingLocation();
        StringBuilder teachingLocationBuilder = new StringBuilder();

        if (StringUtils.isNotBlank(teachingLocation)) {
            teachingLocationBuilder.append(teachingLocation).append(",");
        }
        teachingLocationBuilder.append(vo.getTeachingLocation());
        teachingLocation = Arrays.stream(teachingLocationBuilder.toString().split(",")).distinct().collect(Collectors.joining(","));
        projectBasicInfo.setTeachingLocation(teachingLocation);
        projectBasicInfoMapper.updateById(projectBasicInfo);

        //TODO 获取收件人

        //TODO 获取抄送人

        //生成邮件html
        String emailHtml = generateEmailHtml(courseOverviewVo, vo);

        // 发送邮件
        MailUtils.send("zhang.weidong@supcon.net.cn", "fei.jiaqi@supcon.net.cn,liu.lang@supcon.net.cn","", "项目实施通知", emailHtml, true);
        return true;
    }

    @Override
    public TableDataInfo<ProjectScheduleInfo> getProjectSchedule(String projectName, String projectSchedule, PageQuery pageQuery) {

        IPage<ProjectScheduleInfo> page = projectBasicInfoMapper.selectProjectSchedule(pageQuery.build(), projectName);

        List<ProjectScheduleInfo> projectScheduleInfos = page.getRecords();

        projectScheduleInfos.forEach(
            projectScheduleInfo -> {
                List<String> nodes = new ArrayList<>(Arrays.asList("年度计划发布", "大纲开发中", "教材开发中"));
                if (StringUtils.isNotBlank(projectScheduleInfo.getCourseNames())) {
                    nodes.addAll(Arrays.stream(projectScheduleInfo.getCourseNames().split(",")).toList());
                }
                nodes.addAll(Arrays.asList("教材资料准备中", "结案"));
                projectScheduleInfo.setScheduleDetail(nodes);
                projectScheduleInfo.setIndex(2);
            }
        );

        return TableDataInfo.build(page);
    }

    /**
     * 查询已实施的记录详情
     *
     * @param implementRecordId 实施记录id
     * @return
     */
    @Override
    public ImplementProjectInfoVo queryImplementedProjectInfo(Long implementRecordId) {
        ImplementProjectInfoVo implementProjectInfoVo = courseImplementRecordMapper.selectImplementedProjectInfo(implementRecordId);
        if (Objects.isNull(implementProjectInfoVo)) {
            throw new BaseException("实施记录不存在");
        }

        //获取学员列表信息
        List<StudentInfoVo> studentInfoVos = getStudentInfoVos(implementProjectInfoVo.getEntryUser());

        implementProjectInfoVo.setStudents(studentInfoVos);
        return implementProjectInfoVo;
    }

    private String generateEmailHtml(CourseOverviewVo courseOverviewVo, ImplementProjectDetailVo vo) {

        SysDictDataVo teachLocation = sysDictDataMapper.selectVoOne(
            Wrappers.<SysDictData>lambdaQuery()
                .eq(SysDictData::getDictType, "ots_teaching_position")
                .eq(SysDictData::getDictValue, vo.getTeachingLocation())
        );

        //获取学员的id列表
        List<StudentInfoVo> students = getStudentInfoVos(vo.getEntryUser());

        Date beginTime = vo.getBeginTime();
        Date endTime = vo.getEndTime();
        Map<String, Object> data = new HashMap<>();

        data.put("projectName", vo.getProjectName());
        data.put("datetime", DateUtil.format(beginTime, "yyyy年MM月dd日 HH:mm~") + DateUtil.format(endTime, "HH:mm"));
        data.put("date", DateUtil.format(beginTime, "MM月dd日"));
        data.put("week", DateUtil.dayOfWeekEnum(beginTime).toChinese());
        data.put("time", DateUtil.format(beginTime, "HH:mm~") + DateUtil.format(endTime, "HH:mm"));
        data.put("teachObject", vo.getTeachObject());
        data.put("teachLocation", teachLocation.getDictLabel());
        data.put("projectLeaderName", vo.getProjectLeaderName());
        data.put("teacherNames", courseOverviewVo.getTeacherNames());
        data.put("students", students);

        Configuration configuration = new Configuration(Configuration.VERSION_2_3_33);
        configuration.setDefaultEncoding("UTF-8");
        configuration.setClassLoaderForTemplateLoading(this.getClass().getClassLoader(), "templates");
        Template template = null;
        String emailHtml;
        try {
            template = configuration.getTemplate("项目实施通知.ftl");
            emailHtml = FreeMarkerTemplateUtils.processTemplateIntoString(template, data);
        } catch (IOException | TemplateException e) {
            throw new RuntimeException(e);
        }
        return emailHtml;
    }
}
