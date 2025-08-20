package com.supcon.ots.develop.service;

import com.supcon.ots.develop.domain.vo.QuestionsVo;
import com.supcon.ots.develop.domain.bo.QuestionsBo;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 问卷问题Service接口
 *
 * @author zhangweidong
 * @date 2024-09-15
 */
public interface IQuestionsService {

    /**
     * 查询问卷问题
     *
     * @param questionId 主键
     * @return 问卷问题
     */
    QuestionsVo queryById(Long questionId);

    /**
     * 分页查询问卷问题列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 问卷问题分页列表
     */
    TableDataInfo<QuestionsVo> queryPageList(QuestionsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的问卷问题列表
     *
     * @param bo 查询条件
     * @return 问卷问题列表
     */
    List<QuestionsVo> queryList(QuestionsBo bo);

    /**
     * 新增问卷问题
     *
     * @param bo 问卷问题
     * @return 是否新增成功
     */
    Boolean insertByBo(QuestionsBo bo);

    /**
     * 修改问卷问题
     *
     * @param bo 问卷问题
     * @return 是否修改成功
     */
    Boolean updateByBo(QuestionsBo bo);

    /**
     * 校验并批量删除问卷问题信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
