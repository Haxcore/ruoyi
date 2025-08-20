package com.supcon.ots.develop.domain;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@TableName("ots_teacher_class_hour")
public class TeacherClassHour implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 讲师课时id
     */
    @TableId(value = "teacher_class_hour_id")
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
     * 课时
     */
    private Double classHour;
}
