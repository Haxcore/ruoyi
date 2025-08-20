package com.supcon.ots.develop.service.impl;

import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.supcon.ots.develop.domain.bo.QuestionsBo;
import com.supcon.ots.develop.domain.vo.QuestionsVo;
import com.supcon.ots.develop.domain.Questions;
import com.supcon.ots.develop.mapper.QuestionsMapper;
import com.supcon.ots.develop.service.IQuestionsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 问卷问题Service业务层处理
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
@RequiredArgsConstructor
@Service
public class QuestionsServiceImpl implements IQuestionsService {

    private final QuestionsMapper baseMapper;

    /**
     * 查询问卷问题
     *
     * @param questionId 主键
     * @return 问卷问题
     */
    @Override
    public QuestionsVo queryById(Long questionId){
        return baseMapper.selectVoById(questionId);
    }

    /**
     * 分页查询问卷问题列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 问卷问题分页列表
     */
    @Override
    public TableDataInfo<QuestionsVo> queryPageList(QuestionsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Questions> lqw = buildQueryWrapper(bo);
        Page<QuestionsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的问卷问题列表
     *
     * @param bo 查询条件
     * @return 问卷问题列表
     */
    @Override
    public List<QuestionsVo> queryList(QuestionsBo bo) {
        LambdaQueryWrapper<Questions> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Questions> buildQueryWrapper(QuestionsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Questions> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getQuestionnaireId() != null, Questions::getQuestionnaireId, bo.getQuestionnaireId());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), Questions::getTitle, bo.getTitle());
        lqw.eq(bo.getTitleSort() != null, Questions::getTitleSort, bo.getTitleSort());
        lqw.eq(StringUtils.isNotBlank(bo.getQuestion()), Questions::getQuestion, bo.getQuestion());
        lqw.eq(bo.getQuestionSort() != null, Questions::getQuestionSort, bo.getQuestionSort());
        lqw.eq(StringUtils.isNotBlank(bo.getQuestionType()), Questions::getQuestionType, bo.getQuestionType());
        return lqw;
    }

    /**
     * 新增问卷问题
     *
     * @param bo 问卷问题
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(QuestionsBo bo) {
        Questions add = MapstructUtils.convert(bo, Questions.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setQuestionId(add.getQuestionId());
        }
        return flag;
    }

    /**
     * 修改问卷问题
     *
     * @param bo 问卷问题
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(QuestionsBo bo) {
        Questions update = MapstructUtils.convert(bo, Questions.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Questions entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除问卷问题信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
