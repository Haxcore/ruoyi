package com.supcon.train.course.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serial;

/**
 * 课程评价对象 ots_train_course_comment
 *
 * @author lijiaxin
 * @date 2025-03-04
 */
@Data
@TableName("ots_train_course_comment")
public class CourseComment extends BaseEntity {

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
     * 人员id，评价人
     */
    private Long userId;

    /**
     * 删除标志位，0-未删除，2-已删除
     */
    @TableLogic
    private String delFlag;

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
