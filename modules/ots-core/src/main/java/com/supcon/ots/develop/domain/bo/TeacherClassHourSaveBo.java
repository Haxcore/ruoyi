package com.supcon.ots.develop.domain.bo;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TeacherClassHourSaveBo{

    /**
     * 讲师课时id
     */
    @NotNull(message = "讲师课时id不能为空")
    private Long teacherClassHourId;

    /**
     * 讲师id
     */
    @NotNull(message = "讲师id不能为空")
    private Long teacherId;

    /**
     * 课时
     */
    @NotNull(message = "讲师课时不能为空")
    private Double classHour;
}
