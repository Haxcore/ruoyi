package com.supcon.ots.develop.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.ots.develop.domain.ProjectOutline;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 项目大纲视图对象 ots_project_outline
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectOutline.class)
public class ProjectOutlineVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目大纲id
     */
    @ExcelProperty(value = "项目大纲id")
    private Long projectOutlineId;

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
     * 项目需求类型
     */
    @ExcelProperty(value = "项目需求类型")
    private String projectDemandType;

    /**
     * 情况概述
     */
    @ExcelProperty(value = "情况概述")
    private String situationOverview;

    /**
     * 补充事项说明
     */
    @ExcelProperty(value = "补充事项说明")
    private String replenishItem;


}
