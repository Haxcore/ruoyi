package com.supcon.ots.demand.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.demand.domain.DemandProgramme;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 需求方案视图对象 ots_demand_programme
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@AutoMapper(target = DemandProgramme.class)
public class DemandProgrammeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 方案id
     */
    private String programmeId;

    /**
     * 方案名称
     */
    private String programmeName;

    /**
     * 时间
     */
    private Date programmeTime;

    /**
     * 编写人
     */
    private Long programmePerson;

    /**
     * 编写人姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "programmePerson")
    private String programmePersonName;

    /**
     * 方案内容
     */
    private Long programmeContent;

    /**
     * 方案内容URL
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL, mapper = "programmeContent")
    private String programmeContentUrl;

    /**
     * 方案内容文件名
     */
    @Translation(type = TransConstant.OSS_ID_TO_ORIGINAL_NAME, mapper = "programmeContent")
    private String programmeContentFileName;

}
