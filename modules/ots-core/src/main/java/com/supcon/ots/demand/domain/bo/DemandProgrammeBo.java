package com.supcon.ots.demand.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.demand.domain.DemandProgramme;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 需求方案业务对象 ots_demand_programme
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DemandProgramme.class, reverseConvertGenerate = false)
public class DemandProgrammeBo extends BaseEntity {

    /**
     * 方案id
     */
    private Long programmeId;

    /**
     * 方案名称
     */
    @NotBlank(message = "方案名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String programmeName;

    /**
     * 时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @NotNull(message = "时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date programmeTime;

    /**
     * 编写人
     */
    private Long programmePerson;

    /**
     * 方案内容
     */
    private Long programmeContent;


}
