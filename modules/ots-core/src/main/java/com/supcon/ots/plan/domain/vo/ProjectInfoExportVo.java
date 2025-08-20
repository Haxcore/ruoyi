package com.supcon.ots.plan.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ProjectInfoExportVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    private Integer index;

    /**
     * 分类
     */
    private String projectType;

    /**
     * 据点
     */
    private String place;

    /**
     * 专业
     */
    private String subject;

    /**
     * 培训项目名称
     */
    private String projectName;

    /**
     * 项目编号
     */
    private String projectNo;

    /**
     * 项目内容
     */
    private String projectContent;

    /**
     * 培训对象
     */
    private String teachObject;

    private String teacherNames;

    private String projectLeader;

    /**
     * 是否新设课程 0否 1是
     */
    private String isNew;

    private String leader1;
    private String leader2;
    private String leader3;
    private String leader4;
    private String leader5;
    private String leader6;
    private String leader7;
    private String leader8;
    private String leader9;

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

    private String teacher1;
    private String teacher2;
    private String teacher3;

    private String plan;

    private String one;

    private String two;

    private String three;

    private String four;

    private String five;

    private String six;

    private String seven;

    private String eight;

    private String nine;

    private String ten;

    private String eleven;

    private String twelve;

    private String planImplementMonth;

    /**
     * 单次人数
     */
    private Long singlePersonNumber;

    /**
     * 每月批次
     */
    private Long monthlyBatches;

    /**
     * 累计批次
     */
    private Long totalBatches;

    /**
     * 累计人数
     */
    private Long totalPersonNumber;

    /**
     * 课时人数
     */
    private Long hourMultNumber;
    /**
     * 总课时
     */
    private Long totalClassHour;

    /**
     * 备注
     */
    private String remark;
}
