package com.supcon.ots.plan.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.plan.domain.DeptEntry;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 部门报名表视图对象 ots_dept_entry
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DeptEntry.class)
public class DeptEntryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long entryId;

    /**
     * 月度报名表id
     */
    private Long monthlyEntryId;

    /**
     * 项目实施id
     */
    private Long projectImplementId;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 课程名
     */
    private String courseName;

    /**
     * 部门名称
     */
    @Translation(type = TransConstant.DEPT_ID_TO_NAME, mapper = "deptId")
    private String deptName;

    /**
     * 项目类型
     */
    private String projectType;

    /**
     * 讲师姓名
     */
    private String teacherNames;

    /**
     * 项目ld
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME)
    private Long projectLeader;

    /**
     * 授课地点
     */
    private String teachingLocation;

    /**
     *  开始时间
     */
    private Date beginTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 项目名
     */
    private String projectName;

    /**
     * 授课对象
     */
    private String teachObject;

    /**
     * 状态 0待报名、1待审批、2待修改、3已报名
     */
    private String status;


}
