package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseComment;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程评价对象 ots_train_course_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseComment.class, reverseConvertGenerate = false)
public class CourseCommentBo extends BaseEntity {

    /**
     * 主键id
     */
    private Long id;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 人员id，评价人
     */
    private Long userId;

    /**
     * 课程安排合理
     */
    private Double arrangeRate;

    /**
     * 服务热情周到
     */
    private Double serviceRate;

    /**
     * 培训资料齐全
     */
    private Double materialsRate;

    /**
     * 培训场地设施良好
     */
    private Double siteFacilityRate;

    /**
     * 教学组织严密
     */
    private Double teachOrganizationRate;

    /**
     * 培训对今后工作有帮助
     */
    private Double helpfulRate;

    /**
     * 对学员管理严格
     */
    private Double strictRate;

    /**
     * 我愿将此培训推荐给别人
     */
    private Double recommendRate;
}
