package com.supcon.ots.demand.domain.bo;

import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.ots.demand.domain.DemandRecord;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 调研记录业务对象 ots_demand_record
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DemandRecord.class, reverseConvertGenerate = false)
public class DemandRecordBo extends BaseEntity {

    /**
     * 记录id
     */
    private Long recordId;

    /**
     * 调研记录名称
     */
    @NotBlank(message = "调研记录名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recordName;

    /**
     * 调研职场
     */
    @NotBlank(message = "调研职场不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recordPlace;

    /**
     * 调研时间
     */
    @NotNull(message = "调研时间不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date recordTime;

    /**
     * 记录人
     */
    private Long recordPerson;

    /**
     * 调研内容
     */
    private Long recordContent;


}
