package com.supcon.ots.plan.domain.bo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目实施业务对象 ots_project_implement
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@Data
@EqualsAndHashCode
public class ProjectImplementSearchBo {

    /**
     * 实施年份
     */
    @NotBlank(message = "实施年份不能为空")
    private String implementYear;

    /**
     * 实施月份
     */
    @NotBlank(message = "实施月份不能为空")
    private String implementMonth;

    /**
     * 项目名
     */
    private String projectName;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 专业
     */
    private String subject;

}
