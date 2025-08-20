package com.supcon.ots.plan.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Data
@AutoMapper(target = ImplementChangeVo.class)
public class ImplementChangeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 实施变更id
     */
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
     * 状态
     */
    private String status;

    /**
     * 实施日期
     */
    private Date implDate;

}
