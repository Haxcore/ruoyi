package com.supcon.ots.develop.domain.bo;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class ProjectBasicInfoSearchBo {

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 专业
     */
    private String subject;

    /**
     * 年份
     */
    private String year;

}
