package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.ProjectBasicInfo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目基础信息业务对象 ots_project_basic_info
 *
 * @author 张卫东
 * @date 2024-05-23
 */
@Data
@EqualsAndHashCode
@AutoMapper(target = ProjectBasicInfo.class, reverseConvertGenerate = false)
public class ProjectBasicInfoBo{

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 分类 0实训 1理论培训
     */
    private String projectType;

    /**
     * 专业
     */
    private String subject;

}
