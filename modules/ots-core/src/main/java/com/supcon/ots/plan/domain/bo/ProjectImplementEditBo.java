package com.supcon.ots.plan.domain.bo;

import com.supcon.ots.plan.domain.ProjectImplement;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 新增项目实施业务对象
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@Data
@EqualsAndHashCode
@AutoMapper(target = ProjectImplement.class, reverseConvertGenerate = false)
public class ProjectImplementEditBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectImplementId;

    /**
     * 课程id
     */
    @NotNull(message = "课程id不能为空")
    private String courseId;

    /**
     * 总批次
     */
    @NotNull(message = "总批次不能为空")
    private Integer totalBatches;

    /**
     * 实施批次
     */
    @NotNull(message = "实施批次不能为空")
    private Integer batches;

    /**
     * 实施日期 yyyy-MM-dd
     */
    @NotNull(message = "实施日期不能为空")
    private Date implDate;

    /**
     * 授课地点
     */
    @NotBlank(message = "授课地点不能为空")
    private String teachingLocation;

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间不能为空")
    private Date beginTime;

    /**
     * 结束时间
     */
    @NotNull(message = "结束时间不能为空")
    private Date endTime;

    /**
     * 部门负责人出勤人数
     */
    @NotBlank(message = "部门负责人出勤人数不能为空")
    private String departmentHeadcount;
}
