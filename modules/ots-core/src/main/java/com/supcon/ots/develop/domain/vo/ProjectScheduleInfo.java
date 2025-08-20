package com.supcon.ots.develop.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
public class ProjectScheduleInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目Id
     */
    private Long projectId;

    /**
     * 项目名
     */
    private String projectName;

    /**
     * 专业
     */
    private String subject;

    /**
     * 年份
     */
    private String year;

    /**
     * 项目Ld
     */
    private Long projectLeader;

    /**
     * 项目Ld姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String projectLeaderName;

    /**
     * 项目进度
     */
    private String projectSchedule;

    /**
     * 课程名列表
     */
    private String courseNames;

    /**
     * 进度下标
     */
    private Integer index;

    /**
     * 进度详情
     */
    private List<String> scheduleDetail;

}
