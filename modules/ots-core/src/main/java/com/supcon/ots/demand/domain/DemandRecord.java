package com.supcon.ots.demand.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 调研记录对象 ots_demand_record
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_demand_record")
public class DemandRecord extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录id
     */
    @TableId(value = "record_id")
    private Long recordId;

    /**
     * 调研记录名称
     */
    private String recordName;

    /**
     * 调研职场
     */
    private String recordPlace;

    /**
     * 调研时间
     */
    private Date recordTime;

    /**
     * 记录人
     */
    private Long recordPerson;

    /**
     * 调研内容
     */
    private Long recordContent;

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
