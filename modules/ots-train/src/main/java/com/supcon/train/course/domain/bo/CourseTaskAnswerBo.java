package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseTaskAnswer;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程任务记录业务对象 ots_train_course_task_answer
 *
 * @author lijiaxin
 * @date 2025-02-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseTaskAnswer.class, reverseConvertGenerate = false)
public class CourseTaskAnswerBo extends BaseEntity {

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
     * 用户id(创建者)
     */
    private Long userId;

    /**
     * 任务类型，0-文档任务，1-视频任务，2-考试任务
     */
//    @NotBlank(message = "任务类型不能为空", groups = { AddGroup.class, EditGroup.class })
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
}
