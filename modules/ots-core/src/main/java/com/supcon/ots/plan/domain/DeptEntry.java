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
 * 部门报名表对象 ots_dept_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_dept_entry")
public class DeptEntry extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "entry_id")
    private Long entryId;

    /**
     * 月度报名表id
     */
    private Long monthlyEntryId;

    /**
     * 项目实施id
     */
    private Long projectImplementId;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 人数
     */
    private Long headcount;

    /**
     * 报名人
     */
    private String entryUser;

    /**
     * 状态 0待报名、1待审批、2待修改、3已报名
     */
    private String status;

    /**
     * 表单id
     */
    private Long formId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
