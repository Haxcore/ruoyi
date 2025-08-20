package com.supcon.ots.develop.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.ots.develop.domain.ProjectImprovementList;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 项目改善清单视图对象 ots_project_improvement_list
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectImprovementList.class)
public class ProjectImprovementListVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目改善清单id
     */
    @ExcelProperty(value = "项目改善清单id")
    private Long projectImprovementId;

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
     * 改善内容
     */
    @ExcelProperty(value = "改善内容")
    private String improvementContent;

    /**
     * 提交人
     */
    @ExcelProperty(value = "提交人")
    private String submitter;

    /**
     * 完成情况
     */
    @ExcelProperty(value = "完成情况")
    private String completionSituation;

    /**
     * LD签名
     */
    @ExcelProperty(value = "LD签名")
    private String ldSignature;


}
