package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.ProjectBasicInfo;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
@AutoMapper(target = ProjectBasicInfo.class, reverseConvertGenerate = false)
public class ProjectBasicInfoModifyBo {

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    /**
     * 培训项目名称
     */
    @NotBlank(message = "培训项目名称不能为空")
    private String projectName;

    /**
     * 分类 0实训 1理论培训
     */
    private String projectType;

    /**
     * 专业
     */
    @NotBlank(message = "专业不能为空")
    private String subject;

    /**
     * 创建类型
     */
    @NotBlank(message = "创建类型不能为空")
    private String createType;

    /**
     * 据点 0DCC 1DNCS 2分公司 3外部
     */
    private String place;

    /**
     * 项目内容
     */
    private String projectContent;

    /**
     * 培训对象
     */
    private String teachObject;

    /**
     * 讲师
     */
    private String teachers;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 标准学时
     */
    private Long standardClassHour;

    /**
     * 授课次数
     */
    private Long teachNumber;

    /**
     * 单节学时
     */
    private Long singleClassHour;
}
