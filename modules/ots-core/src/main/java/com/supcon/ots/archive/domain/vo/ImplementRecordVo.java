package com.supcon.ots.archive.domain.vo;

import com.supcon.ots.develop.domain.vo.StudentTranscriptVo;
import lombok.Data;

import java.util.Date;
import java.util.List;


/**
 * 课程实施记录视图对象 ots_course_implement_record
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
public class ImplementRecordVo {

    /**
     * 实施记录id
     */
    private Long implementRecordId;

    /**
     * 授课对象
     */
    private String teachObject;

    /**
     * 项目ld
     */
    private String projectLeaderName;

    /**
     * 项目ld手机号
     */
    private String projectLeaderPhonenumber;

    /**
     * 实施日期
     */
    private Date trainingDate;

    /**
     * 签到表
     */
    private String signInSheet;

    /**
     * 培训照片或视频
     */
    private String trainingPhotos;

    /**
     * 实施批次
     */
    private Long batches;

    /**
     * 授课地点
     */
    private String teachingLocation;

    /**
     * 学员成绩单
     */
    private List<StudentTranscriptVo> studentTranscriptVos;

}
