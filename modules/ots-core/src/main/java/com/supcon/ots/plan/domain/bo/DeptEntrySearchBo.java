package com.supcon.ots.plan.domain.bo;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 部门报名表业务对象 ots_dept_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
@EqualsAndHashCode
public class DeptEntrySearchBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 月度报名表id
     */
//    @NotNull(message = "月度报名表id不能为空")
    private Long monthlyEntryId;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 项目LD
     */
    private String projectLeader;

    /**
     * 讲师
     */
    private String teacher;
}
