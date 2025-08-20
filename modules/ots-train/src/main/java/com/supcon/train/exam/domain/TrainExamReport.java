package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 考试报告类（保存考试答案等静态数据）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "ots_train_exam_report")
public class TrainExamReport extends BaseEntity {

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
     * 用户名
     */
    private String userName;
    /**
     * 所有得分
     */
    private Double allGetScore;
    /**
     * 总分
     */
    private Double allScore;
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

    private String ossId;
}
