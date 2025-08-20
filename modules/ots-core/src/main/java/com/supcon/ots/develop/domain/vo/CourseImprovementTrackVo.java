package com.supcon.ots.develop.domain.vo;

import com.supcon.common.translation.annotation.Translation;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.ots.develop.domain.CourseImprovementTrack;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 课程改进跟踪视图对象 ots_course_improvement_track
 *
 * @author ZhangWeiDong
 * @date 2024-10-12
 */
@Data
@AutoMapper(target = CourseImprovementTrack.class)
public class CourseImprovementTrackVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 改善跟踪id
     */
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
     * 课程名
     */
    private String courseName;

    /**
     * 实施日期
     */
    private Date implDate;

    /**
     * 项目LD
     */
    private Long projectLeader;

    /**
     * 项目LD姓名
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectLeader")
    private String projectLeaderName;

    /**
     * 讲师
     */
    private String teachers;

    /**
     * 讲师姓名
     */
    private String teacherNames;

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


}
