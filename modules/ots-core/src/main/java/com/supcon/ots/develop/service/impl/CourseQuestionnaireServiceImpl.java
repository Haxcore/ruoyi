package com.supcon.ots.develop.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.extra.qrcode.QrCodeUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.constants.QuestionType;
import com.supcon.ots.develop.domain.CourseQuestionnaire;
import com.supcon.ots.develop.domain.QuestionnaireTeacher;
import com.supcon.ots.develop.domain.Questions;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireAddBo;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireBo;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireEditBo;
import com.supcon.ots.develop.domain.bo.QuestionsEditBo;
import com.supcon.ots.develop.domain.vo.AnswerRecordInfoVo;
import com.supcon.ots.develop.domain.vo.AnswerRecordVo;
import com.supcon.ots.develop.domain.vo.CourseQuestionnaireVo;
import com.supcon.ots.develop.mapper.AnswerRecordMapper;
import com.supcon.ots.develop.mapper.CourseQuestionnaireMapper;
import com.supcon.ots.develop.mapper.QuestionnaireTeacherMapper;
import com.supcon.ots.develop.mapper.QuestionsMapper;
import com.supcon.ots.develop.service.ICourseQuestionnaireService;
import com.supcon.system.domain.vo.SysOssVo;
import com.supcon.system.service.ISysOssService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 课程问卷Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-09-06
 */
@RequiredArgsConstructor
@Service
public class CourseQuestionnaireServiceImpl implements ICourseQuestionnaireService {

    private final CourseQuestionnaireMapper baseMapper;

    private final QuestionsMapper questionsMapper;

    private final QuestionnaireTeacherMapper questionnaireTeacherMapper;

    private final ISysOssService ossService;

    private final AnswerRecordMapper answerRecordMapper;

    @Value("${dmz.server-url}")
    private String dmzServerUrl;

    /**
     * 查询课程问卷
     *
     * @param questionnaireId 主键
     * @return 课程问卷
     */
    @Override
    public CourseQuestionnaireVo queryById(Long questionnaireId) {
        return baseMapper.selectQuestionnaireVoById(questionnaireId);
    }

    /**
     * 分页查询课程问卷列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课程问卷分页列表
     */
    @Override
    public TableDataInfo<CourseQuestionnaireVo> queryPageList(CourseQuestionnaireBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CourseQuestionnaire> lqw = buildQueryWrapper(bo);
        Page<CourseQuestionnaireVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的课程问卷列表
     *
     * @param bo 查询条件
     * @return 课程问卷列表
     */
    @Override
    public List<CourseQuestionnaireVo> queryList(CourseQuestionnaireBo bo) {
        LambdaQueryWrapper<CourseQuestionnaire> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CourseQuestionnaire> buildQueryWrapper(CourseQuestionnaireBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CourseQuestionnaire> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getProjectId() != null, CourseQuestionnaire::getProjectId, bo.getProjectId());
        lqw.eq(bo.getBeginTime() != null, CourseQuestionnaire::getBeginTime, bo.getBeginTime());
        lqw.eq(bo.getEndTime() != null, CourseQuestionnaire::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), CourseQuestionnaire::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增课程问卷
     *
     * @param bo 课程问卷
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(CourseQuestionnaireAddBo bo) {
        boolean flag = true;

        Long courseId = bo.getCourseId();
        Long count = baseMapper.selectCount(
            Wrappers.<CourseQuestionnaire>lambdaQuery()
                .eq(CourseQuestionnaire::getCourseId, courseId)
        );

        if (count > 0) {
            throw new BaseException("该课程问卷已存在");
        }

        //创建临时文件保存二维码
        File tempFile = FileUtil.createTempFile(".png", true);

        try {
            CourseQuestionnaire courseQuestionnaire = MapstructUtils.convert(bo, CourseQuestionnaire.class);
            long questionnaireId = IdWorker.getId();

            // 生成二维码
            QrCodeUtil.generate(
                String.format("%s?questionnaireId=%s", dmzServerUrl, questionnaireId),
                300, 300, tempFile
            );
            SysOssVo upload = ossService.upload(tempFile);
            courseQuestionnaire.setQuestionnaireId(questionnaireId);
            courseQuestionnaire.setQrCode(upload.getOssId());
            //保存问卷信息
            flag = baseMapper.insert(courseQuestionnaire) > 0 && flag;

            //创建保存问卷与讲师关系
            String[] teacherIds = bo.getTeacherIds().split(",");
            List<QuestionnaireTeacher> questionnaireTeachers = Arrays.stream(teacherIds).map(teacherId -> {
                QuestionnaireTeacher questionnaireTeacher = new QuestionnaireTeacher();
                questionnaireTeacher.setQuestionnaireId(questionnaireId);
                questionnaireTeacher.setTeacherId(Long.parseLong(teacherId));
                return questionnaireTeacher;
            }).toList();
            flag = questionnaireTeacherMapper.insertBatch(questionnaireTeachers) && flag;

            //保存问卷问题信息
            List<Questions> questions = bo.getQuestionsAddBos().stream().map(questionsAddBo -> {
                Questions question = MapstructUtils.convert(questionsAddBo, Questions.class);
                question.setQuestionnaireId(questionnaireId);
                return question;
            }).toList();
            flag = questionsMapper.insertBatch(questions) && flag;

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            tempFile.deleteOnExit();
        }

        if (!flag) {
            throw new BaseException("问卷新增失败");
        }
        return flag;
    }


    /**
     * 修改课程问卷
     *
     * @param bo 课程问卷
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(CourseQuestionnaireEditBo bo) {
        boolean flag = true;

        Long questionnaireId = bo.getQuestionnaireId();
//        Long courseId = bo.getCourseId();
//        Long count = baseMapper.selectCount(
//            Wrappers.<CourseQuestionnaire>lambdaQuery()
//                .eq(CourseQuestionnaire::getCourseId, courseId)
//        );
//
//        if (count > 0) {
//            throw new BaseException("该课程问卷已存在");
//        }
//        baseMapper.selectVoList(
//            Wrappers.<CourseQuestionnaire>lambdaQuery()
//        )

        //修改问卷基础信息
        CourseQuestionnaire courseQuestionnaire = MapstructUtils.convert(bo, CourseQuestionnaire.class);
        flag = baseMapper.updateById(courseQuestionnaire) > 0 && flag;

        //删除问卷问题信息
        flag = questionsMapper.delete(
            Wrappers.<Questions>lambdaQuery()
                .eq(Questions::getQuestionnaireId, questionnaireId)
        ) > 0 && flag;

        //新增问卷问题信息
        List<QuestionsEditBo> questionsEditBos = bo.getQuestionsEditBos();
        List<Questions> questions = questionsEditBos.stream().map(questionsEditBo -> {
            Questions question = MapstructUtils.convert(questionsEditBo, Questions.class);
            question.setQuestionnaireId(questionnaireId);
            return question;
        }).toList();
        flag = questionsMapper.insertBatch(questions) && flag;


        //删除问卷与讲师关联信息
        flag = questionnaireTeacherMapper.delete(
            Wrappers.<QuestionnaireTeacher>lambdaQuery()
                .eq(QuestionnaireTeacher::getQuestionnaireId, questionnaireId)
        ) > 0 && flag;

        //创建保存问卷与讲师关系
        String[] teacherIds = bo.getTeacherIds().split(",");
        List<QuestionnaireTeacher> questionnaireTeachers = Arrays.stream(teacherIds).map(teacherId -> {
            QuestionnaireTeacher questionnaireTeacher = new QuestionnaireTeacher();
            questionnaireTeacher.setQuestionnaireId(questionnaireId);
            questionnaireTeacher.setTeacherId(Long.parseLong(teacherId));
            return questionnaireTeacher;
        }).toList();
        flag = questionnaireTeacherMapper.insertBatch(questionnaireTeachers) && flag;

        if (!flag) {
            throw new BaseException("问卷修改失败");
        }

        return flag;
    }

    /**
     * 校验并批量删除课程问卷信息
     *
     * @param ids     待删除的主键集合
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids) {
        int delete = questionsMapper.delete(
            Wrappers.<Questions>lambdaQuery()
                .in(Questions::getQuestionnaireId, ids)
        );
        return delete > 0 && baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 查询项目问卷列表
     *
     * @param projectId
     * @return
     */
    @Override
    public List<CourseQuestionnaireVo> queryListByPjId(Long projectId) {
        return baseMapper.selectVoByPjId(projectId);
    }

    /**
     * 获取课程内容统计信息
     *
     * @param projectId 项目id
     * @return
     */
    @Override
    public Map<String, List<?>> getCourseContentStatistics(Long projectId) {
        List<AnswerRecordVo> answerRecordVos = answerRecordMapper.selectListByProjectId(projectId);
        Map<String, List<?>> result = new HashMap<>();
        List<AnswerRecordInfoVo> courseContent = getStatisticsByQuestionType(answerRecordVos, QuestionType.COURSE_CONTENT_ASSESSMENT);
        List<AnswerRecordInfoVo> comprehensive = getStatisticsByQuestionType(answerRecordVos, QuestionType.COMPREHENSIVE_ASSESSMENT);

        result.put("courseContent", courseContent);
        result.put("comprehensive", comprehensive);
        List<Map<String, Object>> list = new ArrayList<>();

        Map<String, List<AnswerRecordVo>> collect = answerRecordVos.stream().filter(e -> Objects.nonNull(e.getTeacherId())).collect(Collectors.groupingBy(AnswerRecordVo::getTeacherName));
        collect.forEach((key, value) -> {
            HashMap<String, Object> map = new HashMap<>();
            map.put("teacherName", key);
            map.put("teacherId", value.get(0).getTeacherId());
            map.put("content", getStatisticsByQuestionType(value, QuestionType.TEACHER_ASSESSMENT));
            list.add(map);
        });
        result.put("teacher", list);

        return result;
    }

    /**
     * 获取雷达图统计信息
     *
     * @param projectId 项目Id
     * @return
     */
    @Override
    public Map<String, Object> getRadarChartStatistics(Long projectId) {
        List<AnswerRecordVo> answerRecordVos = answerRecordMapper.selectListByProjectId(projectId);
        Map<String, Object> result = new HashMap<>();

        Map<String, List<?>> courseContent = getRadarDataByQuestionType(answerRecordVos, QuestionType.COURSE_CONTENT_ASSESSMENT);
        result.put("courseContent", courseContent);

        Map<String, List<?>> comprehensive = getRadarDataByQuestionType(answerRecordVos, QuestionType.COMPREHENSIVE_ASSESSMENT);
        result.put("comprehensive", comprehensive);

        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, List<AnswerRecordVo>> collect = answerRecordVos.stream().filter(e -> Objects.nonNull(e.getTeacherId())).collect(Collectors.groupingBy(AnswerRecordVo::getTeacherName));
        collect.forEach((key, value) -> {
            HashMap<String, Object> map = new HashMap<>(getRadarDataByQuestionType(value, QuestionType.TEACHER_ASSESSMENT));
            map.put("teacherName", key);
            list.add(map);
        });
        result.put("teacher", list);

        return result;
    }

    private Map<String, List<?>> getRadarDataByQuestionType(List<AnswerRecordVo> answerRecordVos, String questionType) {
        List<AnswerRecordVo> answerRecordVosFilterByQuestionType = answerRecordVos.stream().filter(answerRecordVo -> questionType.equals(answerRecordVo.getQuestionType())).toList();
        List<String> questions = answerRecordVosFilterByQuestionType.stream().map(AnswerRecordVo::getQuestion).distinct().toList();
        List<HashMap<String, Object>> indicator =questions.stream().map(e -> {
            HashMap<String, Object> map = new HashMap<>();
            map.put("name", e);
            map.put("max", 100);
            return map;
        }).toList();


        Map<String, Map<String, Long>> collect = answerRecordVosFilterByQuestionType.stream().collect(Collectors.groupingBy(AnswerRecordVo::getQuestion, Collectors.groupingBy(AnswerRecordVo::getAnswer, Collectors.counting())));
        Map<String, Long> countGroupByQuestion = answerRecordVosFilterByQuestionType.stream().collect(Collectors.groupingBy(AnswerRecordVo::getQuestion, Collectors.counting()));
        List<String> answers = Arrays.asList("5", "4", "3", "2", "1");
        List<Map<String, Object>> data = new ArrayList<>();
        answers.forEach(e -> {
            List<Double> value = questions.stream().map(a -> getPercentageByAnswer(collect, countGroupByQuestion, a, e)).toList();
            HashMap<String, Object> map = new HashMap<>();
            map.put("name", e);
            map.put("value", value);
            data.add(map);
        });

        Map<String, List<?>> result = new HashMap<>();
        result.put("indicator", indicator);
        result.put("data", data);
        return result;
    }

    /**
     * 获取图标数据
     * @param answerRecordVos 答题记录
     * @param questionType 问题类型
     * @return
     */
    private List<AnswerRecordInfoVo> getStatisticsByQuestionType(List<AnswerRecordVo> answerRecordVos, String questionType) {
        List<AnswerRecordVo> AnswerRecordVosQuestionType = answerRecordVos.stream().filter(question -> questionType.equals(question.getQuestionType())).toList();

        List<String> questions = AnswerRecordVosQuestionType.stream().sorted(Comparator.comparing(AnswerRecordVo::getQuestionSort)).map(AnswerRecordVo::getQuestion).distinct().toList();
        List<AnswerRecordInfoVo> answerRecordInfoVos = new ArrayList<>(questions.size());

        Map<String, Map<String, Long>> collect = AnswerRecordVosQuestionType.stream().collect(Collectors.groupingBy(AnswerRecordVo::getQuestion, Collectors.groupingBy(AnswerRecordVo::getAnswer, Collectors.counting())));
        Map<String, Long> countGroupByQuestion = AnswerRecordVosQuestionType.stream().collect(Collectors.groupingBy(AnswerRecordVo::getQuestion, Collectors.counting()));

        questions.forEach(question -> {
            AnswerRecordInfoVo answerRecordInfoVo = new AnswerRecordInfoVo();
            answerRecordInfoVo.setQuestion(question);
            answerRecordInfoVo.setFive(getPercentageAndCountByAnswer(collect, countGroupByQuestion, question, "5"));
            answerRecordInfoVo.setFour(getPercentageAndCountByAnswer(collect, countGroupByQuestion, question, "4"));
            answerRecordInfoVo.setThree(getPercentageAndCountByAnswer(collect, countGroupByQuestion, question, "3"));
            answerRecordInfoVo.setTwo(getPercentageAndCountByAnswer(collect, countGroupByQuestion, question, "2"));
            answerRecordInfoVo.setOne(getPercentageAndCountByAnswer(collect, countGroupByQuestion, question, "1"));
            answerRecordInfoVos.add(answerRecordInfoVo);
        });
        return answerRecordInfoVos;
    }

    private String getPercentageAndCountByAnswer(Map<String, Map<String, Long>> collect, Map<String, Long> countGroupByQuestion, String question, String answer) {
        Long count = collect.get(question).get(answer);
        double percentage;
        if (Objects.isNull(count)) {
            count = 0L;
            percentage = 0.0;
        } else {
            percentage = (double) count / countGroupByQuestion.get(question) * 100;
            percentage = new BigDecimal(percentage).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }

        return String.format("%d (%.2f%%)", count, percentage);
    }

    private Double getPercentageByAnswer(Map<String, Map<String, Long>> collect, Map<String, Long> countGroupByQuestion, String question, String answer) {
        Long count = collect.get(question).get(answer);
        if (Objects.isNull(count)) {
            return 0.0;
        } else {
           double percentage = (double) count / countGroupByQuestion.get(question) * 100;
           return new BigDecimal(percentage).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
    }
}
