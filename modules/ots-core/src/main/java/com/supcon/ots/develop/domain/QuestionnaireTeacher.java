package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 问卷与讲师关联对象 ots_questionnaire_teacher
 *
 * @author ZhangWeiDong
 * @date 2024-09-18
 */
@Data
@TableName("ots_questionnaire_teacher")
public class QuestionnaireTeacher implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问卷id
     */
    @TableId(type = IdType.INPUT)
    private Long questionnaireId;

    /**
     * 讲师id
     */
    private Long teacherId;


}
