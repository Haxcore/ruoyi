package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 月度报名对象 ots_monthly_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_monthly_entry")
public class MonthlyEntry extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "entry_id")
    private Long entryId;

    /**
     * 名称
     */
    private String name;

    /**
     * 年份
     */
    private String year;

    /**
     * 月份
     */
    private String month;

    /**
     * 状态， 0报名中、1待发布、2已发布
     */
    private String status;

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
