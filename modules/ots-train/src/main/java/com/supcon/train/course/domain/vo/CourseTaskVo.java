package com.supcon.train.course.domain.vo;

import cn.hutool.json.JSONObject;
import com.supcon.train.course.domain.CourseTask;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程任务对象 ots_train_course_task
 *
 * @author lijiaxin
 * @date 2025-02-13
 */
@Data
@AutoMapper(target = CourseTask.class)
public class CourseTaskVo implements Serializable {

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
     * 任务名称
     */
    private String name;

    /**
     * 任务类型，0-文档任务，1-视频任务，2-考试任务
     */
    private String taskType;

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
     * 文件路径
     */
    private String filePath;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 文件类型后缀
     */
    private String fileSuffix;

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
     * 复制出来的考试id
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

    /**
     * 总进度
     */
    private Double sumProcess;

    /**
     * 完成率
     */
    private String completeRate;

    public JSONObject getJSONData() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.putOpt("id", this.getId());
        jsonObject.putOpt("courseId", this.getCourseId());
        jsonObject.putOpt("name", this.getName() != null ? this.getName() : "");
        jsonObject.putOpt("taskType", this.getTaskType());
        jsonObject.putOpt("createBy", this.getCreateBy());
        jsonObject.putOpt("createTime", this.getCreateTime());
        jsonObject.putOpt("updateBy", this.getUpdateBy() != null ? this.getUpdateBy() : "");
        jsonObject.putOpt("updateTime", this.getUpdateTime() != null ? this.getUpdateTime() : "");
        jsonObject.putOpt("filePath", this.getFilePath() != null ? this.getFilePath() : "");
        jsonObject.putOpt("fileName", this.getFileName() != null ? this.getFileName() : "");
        jsonObject.putOpt("startTime", this.getStartTime() != null ? this.getStartTime() : "");
        jsonObject.putOpt("endTime", this.getEndTime() != null ? this.getEndTime() : "");
        jsonObject.putOpt("remark", this.getRemark() != null ? this.getRemark() : "");
        jsonObject.putOpt("mustDone", this.getMustDone());
        jsonObject.putOpt("weight", this.getWeight() != null ? this.getWeight() : "");
        jsonObject.putOpt("minViewTime", this.getMinViewTime());
        jsonObject.putOpt("sourceType", this.getSourceType());
        jsonObject.putOpt("trainingRequirements", this.getTrainingRequirements());
        jsonObject.putOpt("needSign", this.getNeedSign());
        jsonObject.putOpt("checkOnlinePermission", this.getCheckOnlinePermission());
        jsonObject.putOpt("checkOnlineTime", this.getCheckOnlineTime());
        jsonObject.putOpt("examId", this.getExamId() != null ? this.getExamId() : "");
        jsonObject.putOpt("limitPageChange", this.getLimitPageChange());
        jsonObject.putOpt("limitPageTime", this.getLimitPageTime());
        jsonObject.putOpt("limitClipboard", this.getLimitClipboard());

        return jsonObject;
    }
}
