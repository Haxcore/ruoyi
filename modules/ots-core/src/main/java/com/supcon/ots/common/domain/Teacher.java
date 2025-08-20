package com.supcon.ots.common.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 讲师对象 ots_teacher
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_teacher")
public class Teacher extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 讲师id
     */
    @TableId(value = "teacher_id")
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

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
