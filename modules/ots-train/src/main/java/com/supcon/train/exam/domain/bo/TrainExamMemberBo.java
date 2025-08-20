package com.supcon.train.exam.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainExamMember;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考试成员成员业务对象
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TrainExamMember.class, reverseConvertGenerate = false)
public class TrainExamMemberBo extends BaseEntity {

    /**
     * id
     */
    private Long id;

    /**
     * 考试id
     */
    private Long examId;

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

    private String type;
}
