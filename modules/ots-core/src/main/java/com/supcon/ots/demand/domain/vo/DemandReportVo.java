package com.supcon.ots.demand.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.demand.domain.DemandReport;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 需求报告视图对象 ots_demand_report
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@AutoMapper(target = DemandReport.class)
public class DemandReportVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报告ID
     */
    private String reportId;

    /**
     * 报告名称
     */
    private String reportName;

    /**
     * 时间
     */
    private Date reportTime;

    /**
     * 编写人
     */
    private Long reportPerson;

    /**
     * 编写人姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "reportPerson")
    private Long reportPersonName;

    /**
     * 报告内容
     */
    private Long reportContent;

    /**
     * 报告内容URL
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL, mapper = "reportContent")
    private Long reportContentUrl;

    /**
     * 报告内容文件名
     */
    @Translation(type = TransConstant.OSS_ID_TO_ORIGINAL_NAME, mapper = "reportContent")
    private String reportContentFileName;
}
