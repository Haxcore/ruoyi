package com.supcon.ots.develop.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ImplementProjectVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 专业
     */
    private String subject;

    /**
     * 分类 0实训 1理论培训
     */
    private String projectType;

    /**
     * 据点 0DCC 1DNCS 2分公司 3外部
     */
    private String place;

    /**
     * 年份
     */
    private String year;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 项目LD姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String projectLeaderName;

    /**
     * 项目内容
     */
    private String projectContent;

    /**
     * 实施状态
     */
    private String status;

}
