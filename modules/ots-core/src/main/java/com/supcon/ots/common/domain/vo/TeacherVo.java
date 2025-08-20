package com.supcon.ots.common.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.supcon.ots.common.domain.Teacher;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 讲师视图对象 ots_teacher
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Teacher.class)
public class TeacherVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 讲师id
     */
    private Long teacherId;

    /**
     * 讲师编码
     */
    private String teacherCode;

    /**
     * 讲师名称
     */
    private String teacherName;

    /**
     * 用户邮箱
     */
    private String email;

    /**
     * 手机号码
     */
    private String phonenumber;

    /**
     * 工作单位（公司内的是职场，公司外的是单位）
     */
    private String workplace;

    /**
     * 职务
     */
    private String postName;

    /**
     * 用户性别（0男 1女 2未知）
     */
    private String sex;

    /**
     * 讲师类型（0教培讲师 1兼职讲师 2外部讲师）
     */
    private String teacherType;

}
