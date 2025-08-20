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
 * 审批流程发起对象 approval_info
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_info")
public class ApprovalInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 审批流程id
     */
    @TableId(value = "approval_info_id")
    private Long approvalInfoId;

    /**
     * 规则表的groupID
     */
    private Long approvalConfigGroupId;

    /**
     * 表单ID 属于那个表单
     */
    private Long formId;

    /**
     * 发起人
     */
    private Long initiator;

    /**
     * 发起时间
     */
    private Date initiatorTime;

    /**
     * 是否结束流程[1是]
     */
    private String endState;

    /**
     * 流程结束时间
     */
    private Date endTime;

    /**
     * 关联某条数据
     */
    private Long objectId;

    /**
     * 用来记录整个流程进行到那个节点
     */
    private Integer currentNode;

    /**
     * 记录历史经历节点,英文逗号分隔0,1,2,1,2,3 最后一个值和当前节点同步
     */
    private String recordNodeHistory;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
