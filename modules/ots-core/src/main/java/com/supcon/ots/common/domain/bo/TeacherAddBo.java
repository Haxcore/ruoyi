package com.supcon.ots.common.domain.bo;

import com.supcon.ots.common.domain.Teacher;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 讲师业务对象 ots_teacher
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
@Data
@AutoMapper(target = Teacher.class, reverseConvertGenerate = false)
public class TeacherAddBo {

    /**
     * 讲师编号
     */
    @NotBlank(message = "讲师编号不能为空")
    private String teacherCode;

    /**
     * 讲师名称
     */
    @NotBlank(message = "讲师名称不能为空")
    private String teacherName;

    /**
     * 讲师邮箱
     */
    private String email;

    /**
     * 讲师手机号码
     */
    @NotBlank(message = "手机号码不能为空")
    private String phonenumber;

    /**
     * 工作单位（公司内的是职场，公司外的是单位）
     */
    @NotBlank(message = "工作单位不能为空")
    private String workplace;

    /**
     * 讲师性别（0男 1女 2未知）
     */
    @NotBlank(message = "讲师性别不能为空")
    private String sex;

}
