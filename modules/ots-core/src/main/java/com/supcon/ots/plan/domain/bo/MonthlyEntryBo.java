package com.supcon.ots.plan.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.plan.domain.MonthlyEntry;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 月度报名业务对象 ots_monthly_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = MonthlyEntry.class, reverseConvertGenerate = false)
public class MonthlyEntryBo extends BaseEntity {

    /**
     * id
     */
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
     * 状态， 0待报名、 1报名中、2待修改、3已发布
     */
    private String status;

    /**
     * 备注
     */
    private String remark;


}
