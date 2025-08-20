package com.supcon.ots.plan.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.plan.domain.ApprovalRecord;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 审批记录视图对象 approval_record
 *
 * @author zhangweidong
 * @date 2024-04-11
 */
@Data
//@ExcelIgnoreUnannotated
@AutoMapper(target = ApprovalRecord.class)
public class ApprovalRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

//    /**
//     * 审批记录id
//     */
//    @ExcelProperty(value = "审批记录id")
//    private Long approvalRecordId;
//
//    /**
//     * 审批发起表approval_info
//     */
//    @ExcelProperty(value = "审批发起表approval_info")
//    private Long approvalInfoId;
//
//    /**
//     * 表单ID 属于那个表单的流程
//     */
//    @ExcelProperty(value = "表单ID 属于那个表单的流程")
//    private Long formId;

    /**
     * 审批人id
     */
//    @ExcelProperty(value = "审批人id")
    private Long approvalUserId;

    /**
     * 审批人姓名
     */
//    @ExcelProperty(value = "审批人id")
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "approvalUserId")
    private Long approvalUserName;
    /**
     * 审批时间
     */
//    @ExcelProperty(value = "审批时间")
    private Date approvalTime;

    /**
     * 审批意见
     */
//    @ExcelProperty(value = "审批意见")
    private String approvalOpinions;

    /**
     * 审批结果[1:同意；2:拒绝]
     */
//    @ExcelProperty(value = "审批结果[1:同意；2:拒绝]")
    private String approvalResult;

//    /**
//     * 属于哪个节点的审批记录
//     */
//    @ExcelProperty(value = "属于哪个节点的审批记录")
//    private Long approvalNode;

    /**
     * 审批次数
     */
//    @ExcelProperty(value = "审批次数")
    private Long approvalCount;


}
