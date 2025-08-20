package com.supcon.train.course.domain.vo;

import com.supcon.train.course.domain.CourseTask;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程任务记录 ots_train_course_task_answer
 *
 * @author lijiaxin
 * @date 2025-02-19
 */
@Data
@AutoMapper(target = CourseTask.class)
public class CourseTaskAnswerVo implements Serializable {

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
     * 课程任务id
     */
    private Long taskId;

    /**
     * 课程任务名称
     */
    private String taskName;

    /**
     * 用户id(创建者)
     */
    private Long userId;

    /**
     * 人员名称
     */
    private String userName;

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 任务类型，0-文档任务，1-视频任务，2-考试任务
     */
    private String taskType;

    /**
     * 进度
     */
    private Integer process;

    /**
     * 用时
     */
    private Integer useTime;

    /**
     * 考试报告id
     */
    private Long examReportId;

    /**
     * 考试抓拍图片
     */
    private String examSnapPath;
}
