package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_implement_change")
public class ImplementChange extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 实施变更id
     */
    @TableId(value = "implement_change_id")
    private Long implementChangeId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 变更类型
     */
    private String changeType;

    /**
     * 变更原因
     */
    private String changeReason;

    /**
     * 变更前对象id
     */
    private String beforeObjectId;

    /**
     * 变更后对象id
     */
    private String afterObjectId;

    /**
     * 变更前
     */
    private String changeBefore;

    /**
     * 变更后
     */
    private String changeAfter;

    /**
     * 变更年月
     */
    private String changeDate;
    /**
     * 状态
     */
    private String status;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;
}
