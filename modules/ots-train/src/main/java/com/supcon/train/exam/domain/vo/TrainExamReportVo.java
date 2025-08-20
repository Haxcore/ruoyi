package com.supcon.train.exam.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainExamReport;
import com.supcon.train.exam.domain.bo.TrainQuestionAnswerBo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = TrainExamReport.class)
public class TrainExamReportVo extends BaseEntity {
    /**
     * 主键id
     */
    @ExcelIgnore
    private Long id;
    /**
     * 考试id
     */
    @ExcelIgnore
    private Long examId;
    /**
     * 成员id
     */
    @ExcelProperty(value ={"成员编号"})
    private Long userId;
    /**
     * 成员名称
     */
    @ExcelProperty(value ={"成员名"})
    private String userName;

    @ExcelIgnore
    private List<TrainQuestionAnswerBo> answer;
    /**
     * 总分
     */
    @ExcelProperty(value ={"总分"})
    private Double allScore;
    /**
     * 总得分
     */
    @ExcelProperty(value ={"得分"})
    private Double allGetScore;
    /**
     * 是否待批阅 默认为false
     */
    @ExcelIgnore
    private boolean needReview;
    /**
     * 开始时间
     */
    @ExcelProperty(value ={"开始时间"})
    private Date startTime;
    /**
     * 结束时间
     */
    @ExcelProperty(value ={"结束时间"})
    private Date endTime;

    @ExcelProperty(value ={"是否及格"})
    private Boolean passState;

    @ExcelProperty(value ={"部门名称"})
    private String deptName;

    @ExcelIgnore
    private boolean hiddenName;

    private String ossId;

}
