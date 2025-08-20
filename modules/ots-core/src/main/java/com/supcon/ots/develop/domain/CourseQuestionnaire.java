package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 课程问卷对象 ots_course_questionnaire
 *
 * @author ZhangWeiDong
 * @date 2024-09-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_course_questionnaire")
public class CourseQuestionnaire extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问卷id
     */
    @TableId(value = "questionnaire_id")
    private Long questionnaireId;

    /**
     * 问卷名
     */
    private String questionnaireName;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 开始时间
     */
    private Date beginTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     *qrCode
     */
    private Long qrCode;

    /**
     * 状态
     */
    private String status;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
