package com.supcon.train.exam.domain.vo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainExamMember;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考试成员业务对象
 *
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainExamMember.class)
public class TrainExamMemberVo extends BaseEntity {

    /**
     * id
     */
//    @NotNull(message = "主键id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 课程id
     */
//    @NotNull(message = "课程id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long courseId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 成员名称
     */
    private String name;

    private String dept_name;

    private String type;
}
