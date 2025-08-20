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
 * 需求方案对象 ots_demand_programme
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_demand_programme")
public class DemandProgramme extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 方案id
     */
    @TableId(value = "programme_id")
    private Long programmeId;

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
     * 方案内容
     */
    private Long programmeContent;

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
