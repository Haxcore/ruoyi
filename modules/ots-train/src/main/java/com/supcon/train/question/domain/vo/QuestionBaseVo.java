package com.supcon.train.question.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import com.supcon.common.excel.annotation.ExcelDictFormat;
import com.supcon.common.excel.convert.ExcelDictConvert;
import com.supcon.common.excel.convert.ExcelListConvert;
import com.supcon.train.question.domain.QuestionBase;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import java.io.Serializable;
import java.util.List;

/**
 * 试卷题目视图对象
 */
@HeadRowHeight(50)
@Data
@AutoMapper(target = QuestionBase.class)
@ExcelIgnoreUnannotated
public class QuestionBaseVo implements Serializable {
    /**
     * 编码
     */
    private Long code;
    /**
     * 题目id
     */
    @ExcelProperty(value ={"${bigHead}","题目id"})
    private Long id;

    /**
     * 题目标题
     */
    @ExcelProperty(value ={"${bigHead}", "标题"})
    private String questionTitle;

    /**
     * 题干
     */
    @ExcelProperty(value = {"${bigHead}","题干"})
    private String questionContent;

    /**
     * 题目类型
     */
    @ExcelProperty(value = {"${bigHead}","类型"},converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_train_question")
    private String questionType;

    @ExcelProperty(value ={"${bigHead}", "难度"},converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_train_difficult")
    private String difficult;

    @ExcelProperty(value ={"${bigHead}","简介"})
    private String profile;

    @ExcelProperty(value ={"${bigHead}","分数"})
    private float score;

    @ExcelProperty(value ={"${bigHead}", "解析"})
    private String detail;

    @ExcelProperty(value = {"${bigHead}","选项"},converter = ExcelListConvert.class)
    private List<QuestionOpsVo> options;

    @ExcelProperty(value = {"${bigHead}","连线题匹配项"},converter = ExcelListConvert.class)
    private List<QuestionOpsMatchVo> opsMatches;

    @ExcelProperty(value = {"${bigHead}","答案"})
    private String answer;

    @ExcelProperty(value = {"${bigHead}","专业类型"},converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_train_profession")
    private int professional;
}
