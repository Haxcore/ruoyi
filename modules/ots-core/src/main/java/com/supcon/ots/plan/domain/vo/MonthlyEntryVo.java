package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.common.excel.annotation.ExcelDictFormat;
import com.supcon.common.excel.convert.ExcelDictConvert;
import com.supcon.ots.plan.domain.MonthlyEntry;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 月度报名视图对象 ots_monthly_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = MonthlyEntry.class)
public class MonthlyEntryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long entryId;

    /**
     * 名称
     */
    @ExcelProperty(value = "名称")
    private String name;

    /**
     * 年份
     */
    @ExcelProperty(value = "年份")
    private String year;

    /**
     * 月份
     */
    @ExcelProperty(value = "月份")
    private String month;

    /**
     * 状态， 0待报名、 1报名中、2待修改、3已发布
     */
    @ExcelProperty(value = "状态， 0待报名、 1报名中、2待修改、3已发布", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_monthly_entry_type")
    private String status;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
