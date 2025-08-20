package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.common.excel.annotation.ExcelDictFormat;
import com.supcon.common.excel.convert.ExcelDictConvert;
import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.plan.domain.MonthlyPlan;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 月度计划视图对象 ots_monthly_plan
 *
 * @author 张卫东
 * @date 2024-04-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = MonthlyPlan.class)
public class MonthlyPlanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 月度计划名称
     */
    @ExcelProperty(value = "月度计划名称")
    private String planName;

    /**
     * 月度计划id
     */
    private Long planId;
    /**
     * 月度计划年份
     */
    @ExcelProperty(value = "月度计划年份")
    private String planYear;

    /**
     * 月度计划月份
     */
    @ExcelProperty(value = "月度计划月份")
    private String planMonth;

    /**
     * 月度计划编写人id
     */
    @ExcelProperty(value = "年度计划编写人id")
    private Long writerId;

    /**
     * 月度计划编写人姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "writerId")
    private String writerName;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 计划状态 0待编辑 1待审批 2待修改 3已发布 4已发布
     */
    @ExcelProperty(value = "计划状态 0待编辑 1待审批 2待修改 3已发布 4已发布", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_monthly_plan_status")
    private String planStatus;

    /**
     * 表单id
     */
    @ExcelProperty(value = "表单id")
    private Long formId;


}
