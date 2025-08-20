package com.supcon.train.question.service.impl;

import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.TrainPaperQuestion;
import com.supcon.train.exam.mapper.TrainPaperQuestionMapper;
import com.supcon.train.question.annotation.QuestionType;
import com.supcon.train.question.domain.*;
import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.bo.QuestionOpsBo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import com.supcon.train.question.domain.vo.QuestionOpsVo;
import com.supcon.train.question.mapper.QuestionOpsMapper;
import com.supcon.train.question.mapper.QuestionOpsMatchMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.supcon.train.question.mapper.QuestionBaseMapper;
import com.supcon.train.question.service.IQuestionBaseService;

@Service
@RequiredArgsConstructor
public class QuestionBaseServiceImpl extends ServiceImpl<QuestionBaseMapper, QuestionBase> implements IQuestionBaseService {

    public final QuestionBaseMapper baseMapper;
    public final QuestionOpsMapper opsMapper;
    public final TrainPaperQuestionMapper trainPaperQuestionMapper;
    public final QuestionOpsMatchMapper questionOpsMatchMapper;
    @Override
    public int updateByPrimaryKey(QuestionBase record) {
        return baseMapper.updateByPrimaryKey(record);
    }
    @Override
    public int updateBatch(List<QuestionBase> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int batchInsert(List<QuestionBase> list) {
        return baseMapper.batchInsert(list);
    }
    @Override
    public int insertOnDuplicateUpdate(QuestionBase record) {
        return baseMapper.insertOnDuplicateUpdate(record);
    }
    @Override
    public int insertOnDuplicateUpdateSelective(QuestionBase record) {
        return baseMapper.insertOnDuplicateUpdateSelective(record);
    }
    @Override
    public TableDataInfo<QuestionBaseVo> queryPageList(QuestionBaseBo bo, PageQuery pageQuery) {
        // 构建查询条件
        LambdaQueryWrapper<QuestionBase> lqw = buildQueryWrapper(bo);
        // 如果查询条件为空，返回空的分页结果
        if (lqw == null) {
            return TableDataInfo.build(new Page<QuestionBaseVo>());
        }
        // 执行分页查询，返回结果
        Page<QuestionBaseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    public List<QuestionBaseVo> getAllQuestionByPaper(QuestionBaseBo bo) {
        // 根据试卷 ID 获取所有题目
        return baseMapper.selectQuestionsByPaperId(bo.getPId());
    }

    public boolean addQuestion(QuestionBaseBo bo) {
        // 创建题目工厂
        QuestionFactory factory = getQuestionFactory(bo.getQuestionType());
        // 使用工厂创建新题目
        QuestionBase add = factory.createQuestion(bo, this);
        // 在保存之前进行数据校验
        validEntityBeforeSave(add);
        // 插入或更新题目到数据库
        return baseMapper.insertOrUpdate(add);
    }

    @Override
    public boolean updateQuestion(QuestionBaseBo bo) {
        // 获取题目工厂
        QuestionFactory factory = getQuestionFactory(bo.getQuestionType());
        // 更新题目
        QuestionBase update = factory.update(bo, this);
        // 插入或更新题目到数据库
        return baseMapper.insertOrUpdate(update);
    }

    public QuestionFactory getQuestionFactory(QuestionType bo) {
        // 根据题目类型返回对应的工厂实现
        return switch (bo) {
            case SINGLE -> new QuestionSingleChoiceFactory();
            case MULTIPLE -> new QuestionMultiChoiceFactory();
            case BLANK -> new QuestionFillTheBlankFactory();
            case QUEST -> new QuestionQuestFactory();
            case MATCH -> new QuestionMatchFactory();
            case JUDGE -> new QuestionJudgeFactory();
        };
    }
    @Override
    public List<QuestionBaseVo> selectQuestion(QuestionBaseBo bo,PageQuery pageQuery) {

        return baseMapper.selectQuestion(bo);
    }

    @Override
    public boolean delQuestion(Collection<Long> ids) {
        // 批量删除题目
        for (Long id : ids) {
            QuestionBase qb = baseMapper.selectById(id);
            // 如果题目存在，设置其删除标志为 true 并更新
            if (qb != null) {
                qb.setDelFlag(true);
                baseMapper.updateById(qb);
            }
        }
        return true;
    }

    @Override
    public boolean delQuestion(QuestionBaseBo bo) {
        // 根据题目 ID 删除单个题目
        QuestionBase qb = baseMapper.selectById(bo.getId());
        qb.setDelFlag(true);
        return baseMapper.updateById(qb) > 0;
    }

    @Override
    public QuestionBaseVo queryQuestionByID(Long qid) {
        // 根据题目 ID 查询题目信息
        QuestionBase base = baseMapper.selectById(qid);
        QuestionFactory factory = getQuestionFactory(base.getQuestionType());
        // 获取题目详细信息
        return factory.getQuestionInfo(qid, this);
    }

    @Override
    public boolean clone(Long qId) {
        // 克隆题目
        QuestionBaseBo questionBo = baseMapper.selectVoById(qId, QuestionBaseBo.class);
        QuestionFactory factory = getQuestionFactory(questionBo.getQuestionType());
        // 使用工厂创建新题目对象
        QuestionBase question = factory.createQuestion(questionBo, this);
        // 插入或更新新题目到数据库
        baseMapper.insertOrUpdate(question);
        return true;
    }

    private LambdaQueryWrapper<QuestionBase> buildQueryWrapper(QuestionBaseBo bo) {
        // 创建查询条件构造器
        LambdaQueryWrapper<QuestionBase> lqw = Wrappers.lambdaQuery();
        // 根据题目类型过滤
        lqw.eq(bo.getQuestionType() != null && StringUtils.isNotBlank(bo.getQuestionType().toString()),
            QuestionBase::getQuestionType, bo.getQuestionType());
        // 筛选题目标题
        lqw.like(StringUtils.isNotBlank(bo.getQuestionTitle()), QuestionBase::getQuestionTitle, bo.getQuestionTitle());
        // 筛选难度
        lqw.eq(StringUtils.isNotBlank(bo.getDifficult()), QuestionBase::getDifficult, bo.getDifficult());
        // 筛选专业
        lqw.eq(bo.getProfessional() != null, QuestionBase::getProfessional, bo.getProfessional());
        // 模糊匹配题目内容
        lqw.like(StringUtils.isNotBlank(bo.getQuestionContent()), QuestionBase::getQuestionContent, bo.getQuestionContent());
        // 如果有试卷 ID，查询属于该试卷的题目
        if (bo.getPId() != null) {
            LambdaQueryWrapper<TrainPaperQuestion> tpqWrapper = Wrappers.lambdaQuery(TrainPaperQuestion.class)
                .eq(TrainPaperQuestion::getPaperId, bo.getPId());
            List<TrainPaperQuestion> paperQuestions = trainPaperQuestionMapper.selectList(tpqWrapper);
            List<Long> questionIds = paperQuestions.stream().map(TrainPaperQuestion::getQuestionId).toList();
            if (!questionIds.isEmpty()) {
                lqw.in(QuestionBase::getId, questionIds);
            } else {
                return null; // 如果没有题目 IDs，则返回 null
            }
        }
        // 过滤删除标志
        lqw.eq(QuestionBase::isDelFlag, false);
        // 按 ID 升序排列
        lqw.orderByAsc(QuestionBase::getId);
        return lqw;
    }

    private void validEntityBeforeSave(QuestionBase entity) {
        // TODO: 做一些数据校验，如唯一约束
    }

    /**
     * 插入题目选项
     * @param bo 题目业务类
     */
    public void insertQuestionOps(QuestionBaseBo bo) {
        List<QuestionOpsBo> options = bo.getOptions();
        // 如果存在选项，转化并保存到数据库
        if (ArrayUtil.isNotEmpty(options)) {
            Set<QuestionOps> qset = new HashSet<>();
            for (QuestionOpsBo op : options) {
                QuestionOps tops = MapstructUtils.convert(op, QuestionOps.class);
                if (tops != null) {
                    tops.setQId(bo.getId()); // 设置题目 ID
                    qset.add(tops);
                }
            }
            opsMapper.insertOrUpdateBatch(qset); // 批量插入或更新选项
        }
    }

    public void clearQuestionOps(QuestionBaseBo bo) {
        // 根据题目 ID 获取选项，并清空选项
        List<QuestionOpsVo> options = opsMapper.selectVoList(new LambdaQueryWrapper<QuestionOps>()
            .eq(QuestionOps::getQId, bo.getId()));
        if (!options.isEmpty()) {
            // 全量更新，先删除，后添加
            opsMapper.deleteByIds(options.stream().map(QuestionOpsVo::getOpsId).collect(Collectors.toList()));
        }
    }

    public void updateQuestionOps(QuestionBaseBo bo) {
        // 更新题目选项
        List<QuestionOpsVo> options = opsMapper.selectVoList(new LambdaQueryWrapper<QuestionOps>()
            .eq(QuestionOps::getQId, bo.getId()));
        // 全量更新，先删除，后添加
        opsMapper.deleteByIds(options.stream().map(QuestionOpsVo::getOpsId).collect(Collectors.toList()));
        insertQuestionOps(bo); // 重新插入选项
    }
}
