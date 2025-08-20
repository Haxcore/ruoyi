package com.supcon.ots.develop.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.ots.develop.domain.ProjectFocus;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 项目重点说明视图对象 ots_project_focus
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectFocus.class)
public class ProjectFocusVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目重点id
     */
    @ExcelProperty(value = "项目重点id")
    private Long projectFocusId;

    /**
     * 项目id
     */
    @ExcelProperty(value = "项目id")
    private Long projectId;

    /**
     * 培训项目名称
     */
    @ExcelProperty(value = "培训项目名称")
    private String projectName;

    /**
     * 说明
     */
    @ExcelProperty(value = "说明")
    private String explain;


}
