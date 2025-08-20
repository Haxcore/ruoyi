package com.supcon.train.course.domain.vo;

import com.supcon.train.course.domain.CourseMember;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程成员对象 ots_train_course_member
 *
 * @author lijiaxin
 * @date 2025-02-17
 */
@Data
@AutoMapper(target = CourseMember.class)
public class CourseMemberVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long id;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 成员名称
     */
    private String name;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;
}
