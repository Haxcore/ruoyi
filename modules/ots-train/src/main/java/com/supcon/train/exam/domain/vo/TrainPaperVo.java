package com.supcon.train.exam.domain.vo;


import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.annotation.PaperType;
import com.supcon.train.exam.domain.TrainPaper;
import com.supcon.train.question.domain.vo.QuestionBaseVo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;
import java.util.Map;


/**
 * 试卷视图类
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = TrainPaper.class)
public class TrainPaperVo extends BaseEntity {

    private Long id;

    private String name;

    private Integer eId;

    private PaperType type;

    private String description;

    private Map<String, List<QuestionBaseVo>> questions;

    private List<TrainPaperSettingVo> questionSettings;
}
