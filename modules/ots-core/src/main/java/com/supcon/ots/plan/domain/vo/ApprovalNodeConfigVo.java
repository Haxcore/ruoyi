package com.supcon.ots.plan.domain.vo;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.ots.plan.domain.ApprovalNodeConfig;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 审批流程节点规则配置视图对象 approval_node_config
 *
 * @author Lion Li
 * @date 2024-04-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ApprovalNodeConfig.class)
public class ApprovalNodeConfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 配置节点id
     */
    @ExcelProperty(value = "配置节点id")
    private Long approvalConfigId;

    /**
     * 节点名称
     */
    @ExcelProperty(value = "节点名称")
    private String nodeName;

    /**
     * 表单ID 属于那个表单的流程
     */
    @ExcelProperty(value = "表单ID 属于那个表单的流程")
    private Long formId;

    /**
     * 审批人类型[1:人员；2:角色]；注：1存userid、2存roleId
     */
    @ExcelProperty(value = "审批人类型[1:人员；2:角色]；注：1存userid、2存roleId")
    private String currentNodeApproverType;

    /**
     * 审批人id
     */
    @ExcelProperty(value = "审批人id")
    private Long currentNodeApprover;

    /**
     * 审批节点[取值：1~N 从小到大；0：发起节点 、1：是第一个节点、 2：第二个节点 N：是第N个节点；最大的是结束节点]
     */
    @ExcelProperty(value = "审批节点[取值：1~N 从小到大；0：发起节点 、1：是第一个节点、 2：第二个节点 N：是第N个节点；最大的是结束节点]")
    private Long approvalNode;

    /**
     * 分组[标识那些节点是同一个组的]
     */
    @ExcelProperty(value = "分组[标识那些节点是同一个组的]")
    private Long groupId;


}
