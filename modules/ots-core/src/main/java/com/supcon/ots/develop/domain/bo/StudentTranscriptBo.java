package com.supcon.ots.develop.domain.bo;

import com.supcon.ots.develop.domain.StudentTranscript;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 学员成绩单业务对象 ots_student_transcript
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@AutoMapper(target = StudentTranscript.class, reverseConvertGenerate = false)
public class StudentTranscriptBo {

    /**
     * 成绩单id
     */
    @NotNull(message = "成绩单id不能为空")
    private Long transcriptId;

    /**
     * 成绩
     */
    @NotNull(message = "成绩不能为空")
    private Long scores;


}
