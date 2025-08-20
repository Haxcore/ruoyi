package com.supcon.ots.statistics.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProjectStatisticVo {

    /**
     * 项目id
     */
    private Long id;

    /**
     * 项目名
     */
    private String name;

    /**
     * 项目状态
     */
    private String status;

    /**
     * 项目ld
     */
    private Long projectLeader;

    /**
     * 项目ld
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String ld;

    /**
     * 培训时间
     */
    private String time;

    /**
     *总培训人数
     */
    private Integer trainerNumber;

    /**
     * 培训总课时
     */
    private BigDecimal trainingHours;

}
