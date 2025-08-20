package com.supcon.ots.develop.domain.vo;

import com.supcon.ots.develop.domain.StudentTranscript;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 学员成绩单视图对象 ots_student_transcript
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@AutoMapper(target = StudentTranscript.class)
public class StudentTranscriptVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 成绩单id
     */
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
     * 学员工号
     */
    private String username;

    /**
     * 学员姓名
     */
    private String nickName;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 成绩
     */
    private Long scores;


}
