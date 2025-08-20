package com.supcon.train.question.domain.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 试卷题目视图对象
 */
@Data
public class QuestionBaseInfoVo implements Serializable {

    private QuestionBaseVo questionBase;

    //标签ID
    private List<String> tags;
}
