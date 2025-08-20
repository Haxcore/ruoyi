package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 项目实施对象 ots_project_implement
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_project_implement")
public class ProjectImplement extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目实施id
     */
    @TableId(value = "project_implement_id")
    private Long projectImplementId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 月度计划id
     */
    private Long monthlyPlanId;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 总批次
     */
    private Integer totalBatches;

    /**
     * 实施批次
     */
    private Integer batches;

    /**
     * 总课次
     */
    private Integer totalCourses;

    /**
     * 课次
     */
    private Integer courses;

    /**
     * 授课地点
     */
    private String teachingLocation;

    /**
     * 实施日期
     */
    private Date implDate;

    /**
     * 开始时间
     */
    private Date beginTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 部门负责人出勤人数
     */
    private String departmentHeadcount;

    /**
     * 是否变更 0未变更 1变更
     */
    private String isChange;

    /**
     * 实施月份
     */
    private String implMonth;

    /**
     * 备注
     */
    private String remark;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
