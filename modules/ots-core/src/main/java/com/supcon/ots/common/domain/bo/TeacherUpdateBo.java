package com.supcon.ots.common.domain.bo;

import com.supcon.ots.common.domain.Teacher;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 讲师业务对象 ots_teacher
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
@Data

@AutoMapper(target = Teacher.class, reverseConvertGenerate = false)
public class TeacherUpdateBo{

    /**
     * 讲师id
     */
    @NotNull(message = "讲师id不能为空")
    private Long teacherId;

    /**
     * 讲师姓名
     */
    @NotBlank(message = "讲师名不能为空")
    private String teacherName;

    /**
     * 用户邮箱
     */
    @NotBlank(message = "用户邮箱不能为空")
    private String email;

    /**
     * 手机号码
     */
    @NotBlank(message = "手机号码不能为空")
    private String phonenumber;

    /**
     * 工作单位（公司内的是职场，公司外的是单位）
     */
    @NotBlank(message = "工作单位（公司内的是职场，公司外的是单位）不能为空")
    private String workplace;

    /**
     * 讲师性别（0男 1女 2未知）
     */
    @NotBlank(message = "讲师性别不能为空")
    private String sex;

}
