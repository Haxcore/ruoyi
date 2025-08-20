package com.supcon.train.question.domain.bo;


import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.question.annotation.QuestionType;
import com.supcon.train.question.domain.QuestionBase;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.List;

/**
 * 试卷题目业务对象
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = QuestionBase.class, reverseConvertGenerate = false)
public class QuestionBaseBo extends BaseEntity {

    public QuestionBaseBo() {

    }
    public QuestionBaseBo(QuestionType questionType) {
        this.questionType = questionType;
    }

    /**
     * 题目id
     */
    private Long id;
    /**
     * 题目标题
     */
    private String questionTitle;
    /**
     * 题干
     */
    private String questionContent;
    /**
     * 题目类型
     */
    private QuestionType questionType;
    /**
     * 选项(单选、多选、判断、填空、问答、连线)
     */
    private List<QuestionOpsBo> options;
    /**
     * 连线题配对信息
     */
    private List<QuestionOpsMatchBo> matchOps;

    private String difficult;

    private String profile;

    private float score;

    private String detail;

    private String answer;

    private Long pId;

    private Integer professional;
}
