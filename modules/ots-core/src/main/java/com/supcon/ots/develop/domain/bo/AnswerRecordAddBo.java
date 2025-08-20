package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.AnswerRecord;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 问卷记录业务对象 ots_answer_record
 *
 * @author ZhangWeiDong
 * @date 2024-09-21
 */
@Data
@AutoMapper(target = AnswerRecord.class, reverseConvertGenerate = false)
public class AnswerRecordAddBo {

    /**
     * 问卷id
     */
    @NotNull(message = "问卷id不能为空")
    private Long questionnaireId;

    /**
     * 问题id
     */
    @NotNull(message = "问题id不能为空")
    private Long questionId;

    /**
     * 记录
     */
    @NotBlank(message = "记录不能为空")
    private String answer;

    /**
     * 讲师id
     */
    private Long teacherId;
}
