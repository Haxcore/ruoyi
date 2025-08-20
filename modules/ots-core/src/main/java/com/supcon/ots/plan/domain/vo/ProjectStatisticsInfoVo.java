package com.supcon.ots.plan.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class ProjectStatisticsInfoVo {

    private String implMonth;

    private Integer count;

    private String projectName;

    @Translation(type = TransConstant.USER_ID_TO_NICKNAME)
    private Long projectLeader;

}
