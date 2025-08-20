package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.ots.plan.domain.ApprovalFormInfo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 审批流程发起视图对象 approval_info
 *
 * @author Lion Li
 * @date 2024-04-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ApprovalFormInfo.class)
public class ApprovalFormInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 表单ID 属于那个表单
     */
    @ExcelProperty(value = "表单ID 属于那个表单")
    private Long formId;

    /**
     * 表名
     */
    private String tableName;

}
