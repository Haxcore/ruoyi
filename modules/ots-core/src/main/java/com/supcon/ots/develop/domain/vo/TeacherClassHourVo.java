package com.supcon.ots.develop.domain.vo;


import lombok.Data;

@Data
public class TeacherClassHourVo {

    /**
     * 讲师课时id
     */
    private Long teacherClassHourId;

    /**
     * 课程实施记录id
     */
    private Long implementRecordId;

    /**
     * 讲师id
     */
    private Long teacherId;

    /**
     * 讲师名
     */
    private String teacherName;

    /**
     * 课时
     */
    private Double classHour;
}
