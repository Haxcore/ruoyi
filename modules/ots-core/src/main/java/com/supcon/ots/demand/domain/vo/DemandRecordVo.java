package com.supcon.ots.demand.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.demand.domain.DemandRecord;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 调研记录视图对象 ots_demand_record
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Data
@AutoMapper(target = DemandRecord.class)
public class DemandRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录id
     */
    private String recordId;

    /**
     * 调研记录名称
     */
    private String recordName;

    /**
     * 调研职场
     */
    private String recordPlace;

    /**
     * 调研时间
     */
    private Date recordTime;

    /**
     * 记录人
     */
    private Long recordPerson;

    /**
     * 记录人姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "recordPerson")
    private Long recordPersonName;

    /**
     * 调研内容
     */
    private Long recordContent;

    /**
     * 调研内容URL
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL, mapper = "recordContent")
    private Long recordContentUrl;

    /**
     * 调研内容文件名
     */
    @Translation(type = TransConstant.OSS_ID_TO_ORIGINAL_NAME, mapper = "recordContent")
    private String recordContentFileName;

}
