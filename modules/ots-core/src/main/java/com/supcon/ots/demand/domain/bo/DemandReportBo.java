package com.supcon.ots.demand.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.demand.domain.DemandReport;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 需求报告业务对象 ots_demand_report
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DemandReport.class, reverseConvertGenerate = false)
public class DemandReportBo extends BaseEntity {

    /**
     * 报告id
     */
    private Long reportId;

    /**
     * 报告名称
     */
    @NotBlank(message = "报告名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reportName;

    /**
     * 时间
     */
    @NotNull(message = "时间不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date reportTime;

    /**
     * 编写人
     */
    private Long reportPerson;

    /**
     * 报告内容
     */
    private Long reportContent;


}
