package com.supcon.ots.develop.domain;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 学员成绩单对象 ots_student_transcript
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_student_transcript")
public class StudentTranscript extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 成绩单id
     */
    @TableId(value = "transcript_id")
    private Long transcriptId;

    /**
     * 课程实施记录
     */
    private Long implementRecordId;

    /**
     * 学员id
     */
    private Long studentId;

    /**
     * 成绩
     */
    private Long scores;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
