package com.supcon.train.course.domain.vo;

import cn.hutool.json.JSONObject;
import com.supcon.train.course.domain.CourseLecturerComment;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程讲师评价对象 ots_train_course_lecturer_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@AutoMapper(target = CourseLecturerComment.class)
public class CourseLecturerCommentVo implements Serializable {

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
     * 课程评价id
     */
    private Long commentId;

    /**
     * 讲师id
     */
    private Long lecturerId;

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
     * 专业知识水平
     */
    private Double knowledgeRate;

    /**
     * 教学态度
     */
    private Double attitudeRate;

    /**
     * 课程互动性
     */
    private Double interactionRate;

    /**
     * 教学形式灵活
     */
    private Double flexibleRate;

    /**
     * 讲解清楚
     */
    private Double explainRate;

    public JSONObject getJSONData() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.putOpt("id", this.getId());
        jsonObject.putOpt("courseId", this.getCourseId());
        jsonObject.putOpt("commentId", this.getCommentId());
        jsonObject.putOpt("lecturerId", this.getLecturerId());
        jsonObject.putOpt("userId", this.getUserId());
        jsonObject.putOpt("createBy", this.getCreateBy());
        jsonObject.putOpt("createTime", this.getCreateTime());
        jsonObject.putOpt("updateBy", this.getUpdateBy() != null ? this.getUpdateBy() : "");
        jsonObject.putOpt("updateTime", this.getUpdateTime() != null ? this.getUpdateTime() : "");
        jsonObject.putOpt("knowledgeRate", this.getKnowledgeRate());
        jsonObject.putOpt("attitudeRate", this.getAttitudeRate());
        jsonObject.putOpt("interactionRate", this.getInteractionRate());
        jsonObject.putOpt("flexibleRate", this.getFlexibleRate());
        jsonObject.putOpt("explainRate", this.getExplainRate());

        return jsonObject;
    }
}
