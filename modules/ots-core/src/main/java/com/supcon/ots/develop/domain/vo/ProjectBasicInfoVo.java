package com.supcon.ots.develop.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.supcon.common.excel.annotation.ExcelDictFormat;
import com.supcon.common.excel.convert.ExcelDictConvert;
import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 项目基础信息视图对象 ots_project_basic_info
 *
 * @author 张卫东
 * @date 2024-05-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectBasicInfo.class)
public class ProjectBasicInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
     * 分类 0实训 1理论培训
     */
    @ExcelProperty(value = "分类 0实训 1理论培训", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_yearly_category")
    private String projectType;

    /**
     * 专业
     */
    @ExcelProperty(value = "专业", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_subject")
    private String subject;

    /**
     * 据点 0DCC 1DNCS 2分公司 3外部
     */
    @ExcelProperty(value = "据点 0DCC 1DNCS 2分公司 3外部")
    private String place;

    /**
     * 年份
     */
    private String year;

    /**
     * 项目内容
     */
    @ExcelProperty(value = "项目内容")
    private String projectContent;

    /**
     * 培训对象
     */
    @ExcelProperty(value = "培训对象")
    private String teachObject;

    /**
     * 讲师
     */
    @ExcelProperty(value = "讲师")
    private String teachers;

    private String teacherNames;

    /**
     * 项目LD
     */
    @ExcelProperty(value = "项目LD")
    private Long projectLeader;

    /**
     * 项目LD
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String projectLeaderName;

    /**
     * 标准学时
     */
    @ExcelProperty(value = "标准学时")
    private Long standardClassHour;

    /**
     * 授课次数
     */
    @ExcelProperty(value = "授课次数")
    private Long teachNumber;

    /**
     * 单节学时
     */
    @ExcelProperty(value = "单节学时")
    private Long singleClassHour;

    /**
     * 能力要求
     */
    @ExcelProperty(value = "能力要求")
    private String requiredAbility;

    /**
     * 现有能力
     */
    @ExcelProperty(value = "现有能力")
    private String existingAbility;

    /**
     * 能力差距
     */
    @ExcelProperty(value = "能力差距")
    private String abilityGap;

    /**
     * 培训目标
     */
    @ExcelProperty(value = "培训目标")
    private String trainingTarget;

    /**
     * 培训时间
     */
    @ExcelProperty(value = "培训时间")
    private String trainingTime;

    /**
     * 授课地点
     */
    @ExcelProperty(value = "授课地点", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_teaching_position")
    private String teachingLocation;

    /**
     * 项目审查状态
     */
    private String censorStatus;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ots_project_dev_status")
    private String status;

    /**
     * 表单Id
     */
    @ExcelProperty(value = "表单Id")
    private Long formId;


}
