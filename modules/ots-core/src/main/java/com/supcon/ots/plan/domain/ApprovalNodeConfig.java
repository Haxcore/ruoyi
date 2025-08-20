package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 审批流程节点规则配置对象 approval_node_config
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_node_config")
public class ApprovalNodeConfig extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 配置节点id
     */
    @TableId(value = "approval_config_id")
    private Long approvalConfigId;

    /**
     * 节点名称
     */
    private String nodeName;

    /**
     * 表单ID 属于那个表单的流程
     */
    private Long formId;

    /**
     * 审批人类型[1:人员；2:角色]；注：1存userid、2存roleId
     */
    private String currentNodeApproverType;

    /**
     * 审批人id
     */
    private Long currentNodeApprover;

    /**
     * 审批节点[取值：1~N 从小到大；0：发起节点 、1：是第一个节点、 2：第二个节点 N：是第N个节点；最大的是结束节点]
     */
    private Integer approvalNode;

    /**
     * 分组[标识那些节点是同一个组的]
     */
    private Long groupId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
