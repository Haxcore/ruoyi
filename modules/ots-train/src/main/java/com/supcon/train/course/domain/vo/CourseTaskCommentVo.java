package com.supcon.train.course.domain.vo;

import cn.hutool.json.JSONObject;
import com.supcon.train.course.domain.CourseTaskComment;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程任务评价对象 ots_train_course_task_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@AutoMapper(target = CourseTaskComment.class)
public class CourseTaskCommentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long id;

    /**
     * 课程评价id
     */
    private Long commentId;

    /**
     * 课程任务id
     */
    private Long taskId;

    /**
     * 人员id，评价人
     */
    private Long userId;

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
     * 必要性评分
     */
    private Double necessityRate;

    /**
     * 针对性评分
     */
    private Double pertinenceRate;

    /**
     * 提高程度评分
     */
    private Double processRate;

    public JSONObject getJSONData() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.putOpt("id", this.getId());
        jsonObject.putOpt("commentId", this.getCommentId());
        jsonObject.putOpt("taskId", this.getTaskId());
        jsonObject.putOpt("userId", this.getUserId());
        jsonObject.putOpt("createBy", this.getCreateBy());
        jsonObject.putOpt("createTime", this.getCreateTime());
        jsonObject.putOpt("updateBy", this.getUpdateBy() != null ? this.getUpdateBy() : "");
        jsonObject.putOpt("updateTime", this.getUpdateTime() != null ? this.getUpdateTime() : "");
        jsonObject.putOpt("necessityRate", this.getNecessityRate());
        jsonObject.putOpt("pertinenceRate", this.getPertinenceRate());
        jsonObject.putOpt("processRate", this.getProcessRate());

        return jsonObject;
    }
}
