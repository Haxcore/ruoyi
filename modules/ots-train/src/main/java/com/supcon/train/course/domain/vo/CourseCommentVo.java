package com.supcon.train.course.domain.vo;

import cn.hutool.json.JSONObject;
import com.supcon.train.course.domain.CourseComment;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 课程评价对象 ots_train_course_comment
 *
 * @author lijiaxin
 * @date 2025-03-05
 */
@Data
@AutoMapper(target = CourseComment.class)
public class CourseCommentVo implements Serializable {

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

    public JSONObject getJSONData() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.putOpt("id", this.getId());
        jsonObject.putOpt("courseId", this.getCourseId());
        jsonObject.putOpt("userId", this.getUserId());
        jsonObject.putOpt("createBy", this.getCreateBy());
        jsonObject.putOpt("createTime", this.getCreateTime());
        jsonObject.putOpt("updateBy", this.getUpdateBy() != null ? this.getUpdateBy() : "");
        jsonObject.putOpt("updateTime", this.getUpdateTime() != null ? this.getUpdateTime() : "");
        jsonObject.putOpt("arrangeRate", this.getArrangeRate());
        jsonObject.putOpt("serviceRate", this.getServiceRate());
        jsonObject.putOpt("materialsRate", this.getMaterialsRate());
        jsonObject.putOpt("siteFacilityRate", this.getSiteFacilityRate());
        jsonObject.putOpt("teachOrganizationRate", this.getTeachOrganizationRate());
        jsonObject.putOpt("helpfulRate", this.getHelpfulRate());
        jsonObject.putOpt("strictRate", this.getStrictRate());
        jsonObject.putOpt("recommendRate", this.getRecommendRate());

        return jsonObject;
    }
}
