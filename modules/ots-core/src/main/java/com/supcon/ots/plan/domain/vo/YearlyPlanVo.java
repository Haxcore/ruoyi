package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.common.excel.annotation.ExcelDictFormat;
import com.supcon.common.excel.convert.ExcelDictConvert;
import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.plan.domain.YearlyPlan;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 年度计划视图对象 yearly_plan
 *
 * @author wave lau
 * @date 2024-03-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = YearlyPlan.class)
public class YearlyPlanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 年度计划id
     */
//    @ExcelProperty(value = "年度计划id")
    private Long planId;

    /**
     * 年度计划名称
     */
    @ExcelProperty(value = "年度计划名称")
    private String planName;

    /**
     * 年度计划年份
     */
    @ExcelProperty(value = "年度计划年份")
    private String planYear;

    /**
     * 年度计划编写人id
     */
    @ExcelProperty(value = "年度计划编写人")
    private Long writerId;

    /**
     * 年度计划编写人姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "writerId")
    private Long writerName;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 计划状态 0未完成 1待审批 2待修改 3已发布
     */
    @ExcelProperty(value = "计划状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "year_plan_status")
    private String planStatus;

    /**
     * 表单id
     */
    private Long formId;
}
