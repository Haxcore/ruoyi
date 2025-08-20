package com.supcon.ots.statistics.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class LearnerLedgerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 学员id
     */
    private Long learnerId;

    /**
     * 工号
     */
    private String number;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 部门
     */
    @Translation(type = TransConstant.DEPT_ID_TO_NAME, mapper = "deptId")
    private String department;

    /**
     * 职称
     */
    private String job;

    /**
     * 总学习课时
     */
    private BigDecimal allLearnTime;
}
