package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.ots.plan.domain.ApprovalInfo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 审批流程发起视图对象 approval_info
 *
 * @author Lion Li
 * @date 2024-04-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ApprovalInfo.class)
public class ApprovalInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 审批流程id
     */
    @ExcelProperty(value = "审批流程id")
    private Long approvalInfoId;

    /**
     * 规则表的groupID
     */
    @ExcelProperty(value = "规则表的groupID")
    private Long approvalConfigGroupId;

    /**
     * 表单ID 属于那个表单
     */
    @ExcelProperty(value = "表单ID 属于那个表单")
    private Long formId;

    /**
     * 发起人
     */
    @ExcelProperty(value = "发起人")
    private Long initiator;

    /**
     * 发起时间
     */
    @ExcelProperty(value = "发起时间")
    private Date initiatorTime;

    /**
     * 是否结束流程[1是]
     */
    @ExcelProperty(value = "是否结束流程[1是]")
    private String endState;

    /**
     * 流程结束时间
     */
    @ExcelProperty(value = "流程结束时间")
    private Date endTime;

    /**
     * 关联某条数据
     */
    @ExcelProperty(value = "关联某条数据")
    private Long objectId;

    /**
     * 用来记录整个流程进行到那个节点
     */
    @ExcelProperty(value = "用来记录整个流程进行到那个节点")
    private Long currentNode;

    /**
     * 记录历史经历节点,英文逗号分隔0,1,2,1,2,3 最后一个值和当前节点同步
     */
    @ExcelProperty(value = "记录历史经历节点,英文逗号分隔0,1,2,1,2,3 最后一个值和当前节点同步")
    private String recordNodeHistory;


}
