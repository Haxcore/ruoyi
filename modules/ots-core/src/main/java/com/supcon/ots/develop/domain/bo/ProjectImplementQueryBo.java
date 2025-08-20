package com.supcon.ots.develop.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 项目实施详情查询参数
 * @author 3362
 */
@Data
public class ProjectImplementQueryBo {

    /**
     * 实施月份
     */
    @NotBlank(message = "实施月份不能为空")
    private String implMonth;

    /**
     * 批次
     */
    @NotNull(message = "实施批次不能为空")
    private Integer batches;

    /**
     * 课程id
     */
    @NotNull(message = "课程id不能为空")
    private Long courseId;
}
