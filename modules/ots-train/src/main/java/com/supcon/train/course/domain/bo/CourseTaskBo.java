package com.supcon.train.course.domain.bo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.course.domain.CourseTask;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 课程任务业务对象 ots_train_course_task
 *
 * @author lijiaxin
 * @date 2025-02-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CourseTask.class, reverseConvertGenerate = false)
public class CourseTaskBo extends BaseEntity {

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
     * 任务名称
     */
//    @NotBlank(message = "任务名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 任务类型，0-文档任务，1-视频任务，2-考试任务
     */
//    @NotBlank(message = "任务类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskType;

    /**
     * 文件id
     */
    private String fileId;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 简介
     */
    private String remark;

    /**
     * 是否必做，0-否，1-是
     */
    private String mustDone;

    /**
     * 权重
     */
    private Double weight;

    /**
     * 最小学习时间
     */
    private int minViewTime;

    /**
     * 来源类型，1-本地，2-知识库
     */
    private String sourceType;

    /**
     * 培训要求
     * A 优秀/能指导他人工作/（100～85）
     * B 良好/能独力工作/（84～75）
     * C 一般/能根据指导书操作/（74～60）
     * D 较差/尚不能操作/（59～0）
     */
    private String trainingRequirements;

    /**
     * 电子签名，0-否，1-是
     */
    private String needSign;

    /**
     * 是否在线验证，0-关闭，1-开启
     */
    private String checkOnlinePermission;

    /**
     * 在线验证次数
     */
    private int checkOnlineTime;

    /**
     * 考试id
     */
    private Long examId;

    /**
     * 是否允许切屏
     */
    private String limitPageChange;

    /**
     * 限制切屏次数
     */
    private int limitPageTime;

    /**
     * 是否允许粘贴
     */
    private String limitClipboard;
}
