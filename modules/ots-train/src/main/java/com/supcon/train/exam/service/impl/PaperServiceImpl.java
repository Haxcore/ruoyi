package com.supcon.train.exam.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.annotation.PaperType;
import com.supcon.train.exam.domain.*;
import com.supcon.train.exam.domain.bo.TrainPaperBo;
import com.supcon.train.exam.domain.bo.TrainPaperQuestionBo;
import com.supcon.train.exam.domain.bo.TrainPaperSettingBo;
import com.supcon.train.exam.domain.vo.TrainExamVo;
import com.supcon.train.exam.domain.vo.TrainPaperSettingVo;
import com.supcon.train.exam.domain.vo.TrainPaperVo;
import com.supcon.train.exam.mapper.TrainExamMapper;
import com.supcon.train.exam.mapper.TrainPaperMapper;
import com.supcon.train.exam.mapper.TrainPaperQuestionMapper;
import com.supcon.train.exam.mapper.TrainPaperSettingNodeMapper;
import com.supcon.train.exam.service.IPaperService;
import com.supcon.train.question.domain.QuestionBase;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.mapper.QuestionBaseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class PaperServiceImpl implements IPaperService {

    private final TrainPaperMapper baseMapper;

    private final TrainPaperSettingNodeMapper tsMapper;

    private final TrainPaperQuestionMapper pqMapper;

    private final QuestionBaseMapper questionBaseMapper;

    private final TrainExamMapper trainExamMapper;
    @Override
    public TableDataInfo<TrainPaperVo> queryPageList(TrainPaperBo bo, PageQuery pageQuery) {

        LambdaQueryWrapper<TrainPaper> lqw = buildQueryWrapper(bo);

        Page<TrainPaperVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    @Override
    public Long add(TrainPaperBo bo) {
        TrainPaper paper = MapstructUtils.convert(bo, TrainPaper.class);
        if (paper != null) {
            baseMapper.insertOrUpdate(paper);
            return paper.getId();
        }else{
            return null;
        }
    }

    @Override
    public boolean remove(List<Long> ids) {
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 保存试卷设置
     *
     * @param bo 试卷业务对象
     * @return 保存是否成功
     */
    @Override
    public R<Boolean> savePaperSetting(TrainPaperBo bo) {
        //全量更新
        List<TrainPaperSetting> batch=new ArrayList<>();
        for (TrainPaperSettingBo tsb:bo.getQuestionSettings()) {
            //判断题目是否存在，数量是否满足
            Long count = questionBaseMapper.selectCount(Wrappers.<QuestionBase>lambdaQuery()
                .eq(QuestionBase::getQuestionType, tsb.getQuestionType())
                .eq(StringUtils.isNotBlank(tsb.getProfessional()), QuestionBase::getProfessional, tsb.getProfessional()));
            if(tsb.getNumber()>count){
                return R.fail("题目类型:"+tsb.getQuestionType()+"数量不足，当前数量为："+count);
            }
            TrainPaperSetting ts = MapstructUtils.convert(tsb, TrainPaperSetting.class);
            batch.add(ts);
        }
        if(bo.getId()!=null){
            tsMapper.delete(new LambdaQueryWrapper<TrainPaperSetting>()
                            .eq(TrainPaperSetting::getPid,bo.getId()));
        }
        return R.ok(tsMapper.insertOrUpdateBatch(batch));
    }

    /**
     * 添加题目到固定考试中
     * @param bo 试卷添加题目业务类
     * @return 添加成功
     */
    @Override
    public boolean addQuestion2Paper(TrainPaperQuestionBo bo) {
        List<Long> ids = bo.getIds();
        List<TrainPaperQuestion> ps=new ArrayList<>();
        for (int i =0 ;i<ids.size();i++) {
            TrainPaperQuestion pq=new TrainPaperQuestion();
            pq.setPaperId(bo.getPaperId());
            pq.setQuestionId(ids.get(i));
            pq.setQuestionOrder(i);
            pq.setQuestionScore(bo.getScore());
            ps.add(pq);
        }
        return pqMapper.insertBatch(ps);
    }

    @Override
    public TrainPaperVo getPaperById(long id) {
        return baseMapper.getPaperInfo(id);
    }

    @Override
    public TrainPaperVo generatePractice(Long pId) {
        //判断试卷类型
        TrainPaperVo trainPaperVo = baseMapper.selectVoById(pId);
        List<QuestionBaseVo> questions = questionBaseMapper.getQuestionDetailList(pId);
        Map<String, List<QuestionBaseVo>> opsMap = new HashMap<>();
        for (QuestionBaseVo question : questions) {
            String type = question.getQuestionType();
            opsMap.putIfAbsent(type, new ArrayList<>());
            opsMap.get(type).add(question);
        }
        trainPaperVo.setQuestions(opsMap);
        return trainPaperVo;
    }
    @Override
    public TrainPaperVo generatePaper(Long pId, Long examId) {
        //判断试卷类型
        TrainPaperVo trainPaperVo = baseMapper.selectVoById(pId);
        TrainExamVo trainExam = trainExamMapper.selectVoById(examId);
        if(trainPaperVo.getType().equals(PaperType.Random)){
            //获取随机考试设置并随机获取题目
            LambdaQueryWrapper<TrainPaperSetting> lqw = Wrappers.<TrainPaperSetting>lambdaQuery()
                .eq(TrainPaperSetting::getPid, pId);
            List<TrainPaperSettingVo> tps=tsMapper.selectVoList(lqw);
            for (TrainPaperSettingVo tp:tps) {
                int number=tp.getNumber();
                String professional=tp.getProfessional();
                if(number==0){
                    continue;
                }
                String type=tp.getQuestionType();
                float score = tp.getScore();
                // 从数据库查询类型为type，数量为number的题目
                List<QuestionBaseVo> questions = questionBaseMapper.getQuestionInfoList(type,null,number,professional);

                //TODO 由于limit限制会限制join子查询数量导致错误，需要重新查询详情根据随机试卷设置对题目赋值
                for (QuestionBaseVo question : questions) {
                    QuestionBaseVo updatedQuestion = questionBaseMapper.getQuestionInfo(question.getId(), question.getQuestionType().toString());
                    question.setOptions(updatedQuestion.getOptions());
                }
                // TODO: 可以对题目进行赋值操作
                if(trainPaperVo.getQuestions()==null){
                    trainPaperVo.setQuestions(new HashMap<>());
                }
                if(trainExam!=null&&trainExam.isRandomOrder()){
                    //选项乱序
                    Collections.shuffle(questions);
                }
                trainPaperVo.getQuestions().put(type,questions);
            }
        }else {
            List<QuestionBaseVo> questions = questionBaseMapper.getQuestionInfoList(null,pId,null,null);

            Map<String, List<QuestionBaseVo>> opsMap = new HashMap<>();

            for (QuestionBaseVo question : questions) {

                String type = question.getQuestionType(); // 假设 getType() 方法可以获取 QuestionBaseVo 的类型

                // 如果 Map 中不存在该类型的 List，先初始化一个
                opsMap.putIfAbsent(type, new ArrayList<>());

                // 将当前问题添加到对应类型的 List 中
                opsMap.get(type).add(question);
            }
            if(trainExam!=null&&trainExam.isRandomOrder()){
                //选项乱序
                for (String type:opsMap.keySet()) {
                    Collections.shuffle(opsMap.get(type));
                }
            }
            trainPaperVo.setQuestions(opsMap);
        }
        return trainPaperVo;
    }
    @Override
    public boolean removeQuestionToPaper(TrainPaperQuestionBo bo) {

        return pqMapper.delete(new LambdaQueryWrapper<TrainPaperQuestion>()
            .eq(TrainPaperQuestion::getPaperId, bo.getPaperId())
            .in(TrainPaperQuestion::getQuestionId, bo.getIds())) > 0;
    }

    @Override
    public boolean existPaper(Long pid) {
        return baseMapper.selectVoById(pid)!=null;
    }

    private LambdaQueryWrapper<TrainPaper> buildQueryWrapper(TrainPaperBo bo) {
        LambdaQueryWrapper<TrainPaper> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getType()!=null,TrainPaper::getType,bo.getType());
        lqw.like(StringUtils.isNotBlank(bo.getName()), TrainPaper::getName, bo.getName());
        lqw.orderByAsc(TrainPaper::getId);
        return lqw;
    }
}
