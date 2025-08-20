package com.supcon.train.exam.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainExamReport;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = TrainExamReport.class, reverseConvertGenerate = false)
public class TrainExamReportBo extends BaseEntity {
    /**
     * 主键id
     */
    private Long id;
    /**
     * 考试id
     */
    private Long examId;
    /**
     * 成员id
     */
    private Long userId;
    /**
     * 答案数据
     */
    private List<TrainQuestionAnswerBo> answer;
    /**
     * 静态名称
     */
    private String userName;

    /**
     * 总得分
     */
    private Double allGetScore;
    /**
     * 是否需要批阅
     */
    private Boolean needReview;
    /**
     * 开始时间
     */
    private Date startTime;
    /**
     * 结束时间
     */
    private Date endTime;
    /**
     * 及格状态
     */
    private Boolean passState;
    /**
     * 总分
     */
    private Double allScore;

    private String deptName;

    private String ossId;
}
