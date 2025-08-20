package com.supcon.train.question.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.question.annotation.QuestionType;
import com.supcon.train.question.domain.QuestionBase;
import com.supcon.train.question.domain.QuestionFactory;
import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;

import java.util.Collection;
import java.util.List;

public interface IQuestionBaseService extends IService<QuestionBase>{


    int updateByPrimaryKey(QuestionBase record);

    int updateBatch(List<QuestionBase> list);

    int batchInsert(List<QuestionBase> list);

    int insertOnDuplicateUpdate(QuestionBase record);

    int insertOnDuplicateUpdateSelective(QuestionBase record);

    TableDataInfo<QuestionBaseVo> queryPageList(QuestionBaseBo bo,PageQuery pageQuery);

    boolean addQuestion(QuestionBaseBo bo);

    boolean updateQuestion(QuestionBaseBo bo);

    boolean delQuestion(Collection<Long> ids);

    boolean delQuestion(QuestionBaseBo bo);

    QuestionBaseVo queryQuestionByID(Long qid);

    boolean clone(Long qId);

    List<QuestionBaseVo> getAllQuestionByPaper(QuestionBaseBo bo);

    QuestionFactory getQuestionFactory(QuestionType bo);

    List<QuestionBaseVo> selectQuestion(QuestionBaseBo bo, PageQuery pageQuery);
}
