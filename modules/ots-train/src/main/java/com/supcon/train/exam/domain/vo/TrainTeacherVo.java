package com.supcon.train.exam.domain.vo;

import com.supcon.train.exam.domain.TrainTeacher;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 考试异常视图
 */
@Data
@AutoMapper(target = TrainTeacher.class)
public class TrainTeacherVo {

    private Long id;

    private Long teacherId;

    String name;

}
