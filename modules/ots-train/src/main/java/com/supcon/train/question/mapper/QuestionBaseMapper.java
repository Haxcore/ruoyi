package com.supcon.train.question.mapper;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.question.domain.QuestionBase;
import java.util.List;

import com.supcon.train.question.domain.bo.QuestionBaseBo;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
@Mapper
public interface QuestionBaseMapper extends BaseMapperPlus<QuestionBase, QuestionBaseVo> {
    /**
     * update record
     *
     * @param record the updated record
     * @return update count
     */
    int updateByPrimaryKey(QuestionBase record);

    int updateBatch(@Param("list") List<QuestionBase> list);

    int batchInsert(@Param("list") List<QuestionBase> list);

    int insertOnDuplicateUpdate(QuestionBase record);

    int insertOnDuplicateUpdateSelective(QuestionBase record);

    @Select("SELECT qb.* " +
        "FROM ots_train_paper_questions tpq " +
        "JOIN ots_train_question_base qb ON tpq.question_id = qb.id " +
        "WHERE tpq.paper_id = #{paperId}")
    List<QuestionBaseVo> selectQuestionsByPaperId(@Param("paperId") Long paperId);

    /**
     * 查询题目详情列表
     * @param type 题目类型
     * @param pid  试卷id
     * @param number 题目数量
     * @param professional 题目专业分类
     * @return 输出视图列表
     */
    List<QuestionBaseVo> getQuestionInfoList(@Param("type") String type,
                                             @Param("pid") Long pid,
                                             @Param("number") Integer number,
                                             @Param("professional") String professional);

    QuestionBaseVo getQuestionInfo(@Param("qid") Long qid,@Param("questionType") String questionType);

    Page<QuestionBaseVo> selectQuestion(Page<Object> build,QuestionBaseBo bo);
    List<QuestionBaseVo> selectQuestion(QuestionBaseBo bo);

    List<QuestionBaseVo> getQuestionDetailList(@Param("pid") Long pid);
    List<QuestionBaseVo> selectQuestionCount(QuestionBaseBo bo);
}
