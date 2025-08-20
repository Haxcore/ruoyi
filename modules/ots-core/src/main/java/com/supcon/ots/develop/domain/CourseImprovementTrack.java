package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 课程改进跟踪对象 ots_course_improvement_track
 *
 * @author ZhangWeiDong
 * @date 2024-10-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_course_improvement_track")
public class CourseImprovementTrack extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 改善跟踪id
     */
    @TableId(value = "improvement_track_id")
    private Long improvementTrackId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 主键id
     */
    private Long courseId;

    /**
     * 实施日期
     */
    private Date implDate;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 讲师
     */
    private String teachers;

    /**
     * 课时
     */
    private Integer courseHour;

    /**
     * 授课内容
     */
    private String teachContent;

    /**
     * 教学方式
     */
    private String teachMethod;

    /**
     * 变更内容
     */
    private String changeContent;

    /**
     * 变更原因
     */
    private String changeReason;

    /**
     * 变更详情
     */
    private String changeDetail;

    /**
     * 实施情况
     */
    private String implementationSituation;

    /**
     * 备注
     */
    private String remark;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
