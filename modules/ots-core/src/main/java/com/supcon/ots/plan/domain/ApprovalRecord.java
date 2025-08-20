package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 审批记录对象 approval_record
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_record")
public class ApprovalRecord extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 审批记录id
     */
    @TableId(value = "approval_record_id")
    private Long approvalRecordId;

    /**
     * 审批发起表approval_info
     */
    private Long approvalInfoId;

    /**
     * 表单ID 属于那个表单的流程
     */
    private Long formId;

    /**
     * 审批人id
     */
    private Long approvalUserId;

    /**
     * 审批时间
     */
    private Date approvalTime;

    /**
     * 审批意见
     */
    private String approvalOpinions;

    /**
     * 审批结果[1:同意；2:拒绝]
     */
    private String approvalResult;

    /**
     * 属于哪个节点的审批记录
     */
    private Integer approvalNode;

    /**
     * 审批次数
     */
    private Integer approvalCount;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
