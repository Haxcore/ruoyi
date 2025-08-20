package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseMember;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 课程成员业务对象 ots_train_course_member
 *
 * @author lijiaxin
 * @date 2025-02-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseMember.class, reverseConvertGenerate = false)
public class CourseMemberBo extends BaseEntity {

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
     * 用户id集合
     */
    private List<Long> userIds;

    /**
     * 部门id集合
     */
    private List<Long> deptIds;

    /**
     * 成员名称
     */
    private String name;
}
