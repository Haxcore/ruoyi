package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.supcon.ots.plan.domain.ProjectImplement;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * 项目实施视图对象 ots_project_implement
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectImplement.class)
public class ProjectImplementVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目实施id
     */
    private Long projectImplementId;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 课程名
     */
    private String courseName;

    /**
     * 讲师ids
     */
    private String teachers;

    /**
     * 讲师姓名
     */
    private String teacherNames;

    /**
     * 总批次
     */
    private Integer totalBatches;

    /**
     * 实施批次
     */
    private Integer batches;

    /**
     * 授课地点
     */
    private String teachingLocation;

    /**
     * 开始时间
     */
    private LocalDateTime beginTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 实施月份
     */
    private String implMonth;

    /**
     * 实施日期
     */
    private LocalDate implDate;

    /**
     * 部门负责人出勤人数
     */
    private String departmentHeadcount;

    /**
     * 课次
     */
    private Integer courses;
//
//    /**
//     * 是否变更 0未变更 1变更
//     */
//    @ExcelProperty(value = "是否变更 0未变更 1变更")
//    private String isChange;

//
//    /**
//     * 备注
//     */
//    @ExcelProperty(value = "备注")
//    private String remark;

}
