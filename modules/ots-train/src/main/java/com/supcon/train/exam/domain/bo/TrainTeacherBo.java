package com.supcon.train.exam.domain.bo;

import com.supcon.train.exam.domain.TrainTeacher;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 考试异常视图
 */
@Data
@AutoMapper(target = TrainTeacher.class)
public class TrainTeacherBo {

    private Long id;

    private Long teacherId;

    String name;

}
