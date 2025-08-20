package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.ots.plan.domain.ChangeShifts;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 倒班信息基础视图对象 ots_change_shifts
 *
 * @author 张卫东
 * @date 2024-04-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ChangeShifts.class)
public class ChangeShiftsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 日期
     */
    @ExcelProperty(value = "日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date date;

    /**
     * 1勤
     */
    @ExcelProperty(value = "1勤")
    private String one;

    /**
     * 2勤
     */
    @ExcelProperty(value = "2勤")
    private String two;

    /**
     * 3勤
     */
    @ExcelProperty(value = "3勤")
    private String three;

    /**
     * 4勤
     */
    @ExcelProperty(value = "4勤")
    private String four;


}
