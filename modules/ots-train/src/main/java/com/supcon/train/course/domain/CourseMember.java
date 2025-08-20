package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;

/**
 * 课程成员对象 ots_train_course_member
 *
 * @author lijiaxin
 * @date 2025-02-17
 */
@Data
@TableName("ots_train_course_member")
public class CourseMember extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id")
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
     * 部门名称
     */
    private String deptName;

    /**
     * 成员名称
     */
    private String name;
}
