package com.supcon.ots.plan.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.plan.domain.YearlyPlan;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 年度计划业务对象 yearly_plan
 *
 * @author 张卫东
 * @date 2024-03-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = YearlyPlan.class, reverseConvertGenerate = false)
public class YearlyPlanBo extends BaseEntity {

    /**
     * 年度计划id
     */
    @NotNull(message = "年度计划id不能为空", groups = {EditGroup.class})
    private Long planId;

    /**
     * 年度计划名称
     */
    @NotBlank(message = "年度计划名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String planName;

    /**
     * 年度计划年份
     */
    @NotBlank(message = "年度计划年份不能为空", groups = {AddGroup.class, EditGroup.class})
    private String planYear;

//    /**
//     * 年度计划编写人id
//     */
//    @NotNull(message = "年度计划编写人id不能为空", groups = {AddGroup.class, EditGroup.class})
//    private Long writerId;

    /**
     * 备注
     */
    private String remark;

    private String planStatus;


}
