package com.supcon.ots.plan.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.plan.domain.DeptEntry;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 部门报名表业务对象 ots_dept_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DeptEntry.class, reverseConvertGenerate = false)
public class DeptEntryBo extends BaseEntity {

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
    @NotBlank(message = "报名人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entryUser;

    /**
     * 状态 0待报名、1待审批、2待修改、3已报名
     */
    private String status;


}
