package com.supcon.ots.develop.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ApprovalProjectVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 审批类型
     */
    private String approvalType;

    /**
     * 专业
     */
    private String subject;

    /**
     * 分类 0实训 1理论培训
     */
    private String projectType;

    /**
     * 据点 0DCC 1DNCS 2分公司 3外部
     */
    private String place;

    /**
     * 项目内容
     */
    private String projectContent;

    /**
     * 项目状态
     */
    private String status;

}
