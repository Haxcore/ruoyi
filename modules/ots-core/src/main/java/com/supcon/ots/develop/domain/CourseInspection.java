package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 课程巡查对象 ots_course_inspection
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_course_inspection")
public class CourseInspection extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 课程巡查id
     */
    @TableId(value = "course_inspection_id")
    private Long courseInspectionId;

    /**
     * 课程计划id
     */
    private Long projectImplementId;

    /**
     * 课程概述Id
     */
    private Long courseOverviewId;

    /**
     * 年份
     */
    private String year;

    /**
     * 星期
     */
    private String week;

    /**
     * 实施日期
     */
    private Date implDate;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 总批次
     */
    private Long totalBatches;

    /**
     * 实施批次
     */
    private Long batches;

    /**
     * 每批人总课次
     */
    private Long totalCourses;

    /**
     * 课次
     */
    private Long courses;

    /**
     * 巡查内容
     */
    private String inspectionContent;

    /**
     * 巡查状态
     */
    private String inspectionStatus;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
