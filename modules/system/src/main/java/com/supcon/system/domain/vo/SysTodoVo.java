package com.supcon.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.system.domain.SysTodo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 待办信息视图对象 ots_todo
 *
 * @author 张卫东
 * @date 2024-05-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysTodo.class)
public class SysTodoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long todoId;

    /**
     * 待办人id
     */
    @ExcelProperty(value = "待办人id")
    private Long userId;

    /**
     * 待办名称
     */
    @ExcelProperty(value = "待办名称")
    private String todoName;

    /**
     * 待办内容
     */
    @ExcelProperty(value = "待办内容")
    private String todoContent;

    /**
     * 0
     */
    @ExcelProperty(value = "0")
    private String todoType;

    /**
     * 路由地址
     */
    @ExcelProperty(value = "路由地址")
    private String router;

    /**
     * 0未处理 1已处理
     */
    @ExcelProperty(value = "0未处理 1已处理")
    private String status;

    /**
     * 创建时间
     */
    private Date createTime;


}
