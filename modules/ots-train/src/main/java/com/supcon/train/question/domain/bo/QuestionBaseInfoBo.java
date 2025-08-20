package com.supcon.train.question.domain.bo;

import com.supcon.train.question.domain.vo.QuestionBaseVo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 试卷题目视图对象
 */
@Data
public class QuestionBaseInfoBo implements Serializable {

    private QuestionBaseVo questionBase;

    //标签ID
    private List<String> tags;
}
