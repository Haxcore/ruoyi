package com.supcon.ots.develop.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 待实施项目详细信息
 * @author 3362
 */
@Data
public class ImplementProjectDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    private String projectId;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目Ld
     */
    private Long projectLeader;

    /**
     * 项目LD姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String projectLeaderName;

    /**
     * 课程计划id
     */
    private Long projectImplementId;

    /**
     * 年份
     */
    private String year;

    /**
     * 实施日期
     */
    private Date implDate;

    /**
     * 总批次
     */
    private Integer totalBatches;

    /**
     * 实施批次
     */
    private Integer batches;

    /**
     * 每批人总课次
     */
    private Integer totalCourses;

    /**
     * 课次
     */
    private Integer courses;

    /**
     * 实施月份
     */
    private String implMonth;

    /**
     * 培训开始时间
     */
    private Date beginTime;

    /**
     * 培训结束时间
     */
    private Date endTime;

    /**
     * 培训地点
     */
    private String teachingLocation;

    /**
     * 培训对象
     */
    private String teachObject;

    /**
     * 培训用户
     */
    @JsonIgnore
    private String entryUser;

    /**
     * 学生列表
     */
    private List<StudentInfoVo> students;

}
