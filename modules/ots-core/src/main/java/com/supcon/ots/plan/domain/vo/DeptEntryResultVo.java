package com.supcon.ots.plan.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 部门报名表视图对象 ots_dept_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
public class DeptEntryResultVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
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

}
