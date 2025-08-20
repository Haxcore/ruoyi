package com.supcon.train.exam.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.redis.utils.RedisUtils;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.train.exam.domain.*;
import com.supcon.train.exam.domain.bo.TrainExamReportBo;
import com.supcon.train.exam.domain.bo.TrainQuestionAnswerBo;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;
import com.supcon.train.exam.domain.vo.TrainTeacherVo;
import com.supcon.train.exam.mapper.TrainExamMapper;
import com.supcon.train.exam.mapper.TrainExamReportMapper;
import com.supcon.train.exam.mapper.TrainQuestionAnswerMapper;
import com.supcon.train.exam.mapper.TrainTeacherMapper;
import com.supcon.train.exam.service.ITrainExamReportService;
import com.supcon.train.question.annotation.QuestionType;
import com.supcon.train.question.domain.QuestionFactory;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.mapper.QuestionBaseMapper;
import com.supcon.train.question.service.IQuestionBaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TrainExamReportServiceImpl implements ITrainExamReportService {
    //成员考试成绩单报告ORM映射
    private final TrainExamReportMapper trainExamReportMapper;
    //题目成员答案ORM映射
    private final TrainQuestionAnswerMapper trainQuestionAnswerMapper;
    //题目ORM映射
    private final QuestionBaseMapper questionBaseMapper;

    private final IQuestionBaseService questionBaseService;

    private final TrainExamMapper trainExamMapper;

    private final TrainTeacherMapper trainTeacherMapper;

    @Override
    public Long submit(TrainExamReportBo bo) {

        TrainExamReport report = MapstructUtils.convert(bo, TrainExamReport.class);
        TrainExam exam = trainExamMapper.selectById(bo.getExamId());
        trainExamReportMapper.insertOrUpdate(report);
        boolean needReview=false;
        double allGetScore=0d;
        double allScore=0d;
        List<TrainQuestionAnswer> batch=new ArrayList<>();
        for (TrainQuestionAnswerBo tqa:bo.getAnswer()) {
            TrainQuestionAnswer ts = MapstructUtils.convert(tqa, TrainQuestionAnswer.class);
            if (report != null && ts != null) {
                ts.setPid(report.getId());
            }
            //计算题目得分
            if (ts != null) {
                QuestionBaseVo qvo=questionBaseMapper.getQuestionInfo(ts.getQid(),ts.getType());
                QuestionFactory questionFactory = questionBaseService.getQuestionFactory(QuestionType.valueOf(qvo.getQuestionType()));
                ts.setQuestionAnswer(qvo.getAnswer());
                double score = questionFactory.calculateScore(qvo,ts);
                BigDecimal bdScore = new BigDecimal(score).setScale(2, RoundingMode.HALF_UP);
                ts.setScore(bdScore.doubleValue());
                if(qvo.getQuestionType().equals(QuestionType.QUEST.toString())){
                    needReview=true;
                }
                if(qvo.getQuestionType().equals(QuestionType.BLANK.toString()) && exam.getAutoReview()){
                    needReview=true;
                }
                String questionText=JSONUtil.toJsonStr(qvo);
                ts.setQuestionText(questionText);
                allScore+=ts.getOriginScore();
                allGetScore+=score;
                ts.setRightState(checkState(ts.getOriginScore(),score));
            }
            batch.add(ts);
        }
        if (report != null) {
            report.setNeedReview(needReview);
            report.setAllGetScore(allGetScore);
            report.setAllScore(allScore);
            if(exam.getPassRate()>0 && allScore>0){
                report.setPassState(allGetScore/allScore>=exam.getPassRate());
            }else{
                report.setPassState(true);
            }
        }
        trainExamReportMapper.updateById(report);
        //报告对象作为持久化字符串插入数据库中，不随着题目及试卷修改而变化
        trainQuestionAnswerMapper.insertOrUpdateBatch(batch);
        RedisUtils.deleteObject((LoginHelper.getUserId()+bo.getExamId().toString()));

        return report.getId();
    }

    @Override
    public TableDataInfo<TrainExamReportVo> list(TrainExamReportBo bo, PageQuery pageQuery) {
        //获取成绩单
        LambdaQueryWrapper<TrainExamReport> lqw = buildQueryWrapper(bo);

        Page<TrainExamReportVo> result = trainExamReportMapper.selectVoPage(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    @Override
    public R<TrainExamReportVo> getInfo(Long eid) {
        TrainExamReportVo vo = trainExamReportMapper.selectReportDetail(eid);
        if(vo!=null){
            TrainExam exam=trainExamMapper.selectById(vo.getExamId());
            if(exam!=null){
                vo.setHiddenName(exam.isHiddenName());
                if(vo.isNeedReview()&&exam.isHiddenName()){
                    vo.setUserName("***");
                    vo.setDeptName("***");
                }
                return R.ok(vo);
            }
        }
        return R.fail("Null");
    }

    @Override
    public R<String> review(TrainExamReportBo bo) {
        //判断是否为指定批阅人或考试创建人
        TrainExam exam = trainExamMapper.selectById(bo.getExamId());
        if(exam!=null){
            Long creator=exam.getCreateBy();
            //获取讲师库
            List<TrainTeacherVo> teacherVos = trainTeacherMapper.selectTeacherList(bo.getExamId());
            if(!teacherVos.isEmpty()){
                boolean containsId = teacherVos.stream()
                    .anyMatch(teacherVo -> teacherVo.getTeacherId().equals(creator));
                boolean containsUser = teacherVos.stream()
                    .anyMatch(teacherVo -> teacherVo.getTeacherId().equals(LoginHelper.getUserId()));
                if (!containsId && !containsUser) {
                    return R.fail("非批阅人无法批阅");
                }
            }else{
                if (!Objects.equals(creator, LoginHelper.getUserId())) {
                    return R.fail("非创建者无法批阅");
                }
            }
        }
        //更新报告批阅状态
        TrainExamReport report = trainExamReportMapper.selectById(bo.getId());
        report.setNeedReview(false);
        trainExamReportMapper.updateById(report);
        Double allGetScore = report.getAllGetScore();
        Double allScore = report.getAllScore();
        //获取当前答案并更新
        List<TrainQuestionAnswerBo> answer = bo.getAnswer();
        List<TrainQuestionAnswer> updates = new ArrayList<>();
        for (TrainQuestionAnswerBo tqa:answer) {
            TrainQuestionAnswer ta = trainQuestionAnswerMapper.selectById(tqa.getId());
            ta.setScore(tqa.getScore());
            ta.setComment(tqa.getComment());
            allGetScore=allGetScore+tqa.getScore();
            ta.setRightState(checkState(ta.getOriginScore(),tqa.getScore()));
            updates.add(ta);
        }
        report.setAllGetScore(allGetScore);

        if(allScore!=null && exam!=null){
            report.setPassState(allGetScore/allScore > exam.getPassRate());
        }
        trainExamReportMapper.updateById(report);
        trainQuestionAnswerMapper.insertOrUpdateBatch(updates);
        return R.ok("");
    }

    /**
     * 判断答案
     * @param allScore 总分
     * @param scoreGet 得分
     * @return 0 错误 、1 正确 、部分正确
     */
    int checkState(double allScore, double scoreGet) {
        // 先检查得分是否小于零
        if (scoreGet < 0) {
            return 0; // 错误
        }
        // 完全正确
        if (scoreGet == allScore) {
            return 1; // 正确
        }
        // 部分正确
        if (scoreGet > 0 && scoreGet < allScore) {
            return 2; // 部分正确
        }
        return 0; // 其他情况视为错误
    }
    private LambdaQueryWrapper<TrainExamReport> buildQueryWrapper(TrainExamReportBo bo) {
        LambdaQueryWrapper<TrainExamReport> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), TrainExamReport::getUserName, bo.getUserName());
        if(bo.getParams().containsKey("rank")){
            lqw.eq(TrainExamReport::getNeedReview, false);
            lqw.orderByAsc(TrainExamReport::getAllGetScore);
        }else{
            lqw.eq(bo.getNeedReview()!=null, TrainExamReport::getNeedReview, bo.getNeedReview());
            lqw.orderByAsc(TrainExamReport::getId);
        }
        lqw.eq(bo.getUserId()!=null,TrainExamReport::getUserId,bo.getUserId());
        lqw.eq(bo.getExamId()!=null,TrainExamReport::getExamId,bo.getExamId());
        return lqw;
    }

    /**
     * 包含考试报告成绩单所有信息（题目答案、成员、用时等）
     */
    private TrainExamReportVo detail(TrainExamReportBo bo){

        return trainExamReportMapper.selectReportDetail(bo.getId());
    }
    public void saveTempAnswer(TrainExamReportBo bo){
        long key = LoginHelper.getUserId()+bo.getExamId();
        RedisUtils.setCacheObject(Long.toString(key),bo);
    }

    @Override
    public TableDataInfo<TrainExamReportVo> rank(TrainExamReportBo bo, PageQuery pageQuery) {

        Page<TrainExamReportVo> result = trainExamReportMapper.selectReportRank(pageQuery.build(),bo.getExamId(),bo.getUserName(),bo.getDeptName(),bo.getUserId());

        Long total =trainExamReportMapper.selectCount(new LambdaQueryWrapper<TrainExamReport>().eq(TrainExamReport::getExamId, bo.getExamId()));

        result.setTotal(total);

        return TableDataInfo.build(result);
    }
}
