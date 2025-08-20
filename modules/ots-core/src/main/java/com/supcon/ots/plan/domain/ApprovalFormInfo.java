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
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_form_info")
public class ApprovalFormInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 表单id
     */
    @TableId(value = "form_id")
    private Long formId;

    /**
     * 表名
     */
    private String tableName;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;

}
