package com.supcon.train.exam.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.annotation.PaperType;
import com.supcon.train.exam.domain.TrainPaper;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.List;

/**
 * 试卷业务逻辑类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainPaper.class, reverseConvertGenerate = false)
public class TrainPaperBo extends BaseEntity {

    private Long id;
    /**
     * 试卷名称
     */
    private String name;

    /**
     * 试卷类型
     */
    private PaperType type;

    private List<TrainPaperSettingBo> questionSettings;
}
