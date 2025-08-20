package com.supcon.ots.demand.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 需求报告对象 ots_demand_report
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_demand_report")
public class DemandReport extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报告id
     */
    @TableId(value = "report_id")
    private Long reportId;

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
     * 报告内容
     */
    private Long reportContent;

    /**
     * 备注
     */
    private String remark;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
