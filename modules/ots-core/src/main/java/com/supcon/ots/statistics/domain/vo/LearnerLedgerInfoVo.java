package com.supcon.ots.statistics.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class LearnerLedgerInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 项目名
     */
    private String project;

    /**
     * 课时
     */
    private Integer time;

    /**
     * ld id
     */
    private Long leader;

    /**
     * LD
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "leader")
    private String projectLeader;

    /**
     * 讲师
     */
    private String teacher;

    /**
     * 培训成绩
     */
    private BigDecimal grade;

    /**
     * 培训日期
     */
    private String date;

}
