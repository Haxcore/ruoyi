package com.supcon.ots.plan.domain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 倒班信息基础对象 ots_change_shifts
 *
 * @author 张卫东
 * @date 2024-04-12
 */
@Data
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = true)
@TableName("ots_change_shifts")
public class ChangeShifts extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Integer id;

    /**
     * 日期
     */
    @ExcelProperty("日期")
    private Date date;

    /**
     * 1勤
     */
    @ExcelProperty("1勤")
    private String one;

    /**
     * 2勤
     */
    @ExcelProperty("2勤")
    private String two;

    /**
     * 3勤
     */
    @ExcelProperty("3勤")
    private String three;

    /**
     * 4勤
     */
    @ExcelProperty("4勤")
    private String four;

    /**
     * 删除标识 0未删除 1已删除
     */
    @TableLogic
    private Integer delFlag;


}
