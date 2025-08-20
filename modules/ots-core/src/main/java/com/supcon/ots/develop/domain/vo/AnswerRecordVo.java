package com.supcon.ots.develop.domain.vo;

import com.supcon.ots.develop.domain.AnswerRecord;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 问卷记录视图对象 ots_answer_record
 *
 * @author ZhangWeiDong
 * @date 2024-09-21
 */
@Data
@AutoMapper(target = AnswerRecord.class)
public class AnswerRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录id
     */
    private Long recordId;

    /**
     * 问卷id
     */
    private Long questionnaireId;

    /**
     * 问题id
     */
    private Long questionId;

    /**
     * 问题类型
     */
    private String questionType;

    /**
     * 问题
     */
    private String question;

    /**
     * 问题序号
     */
    private Integer questionSort;

    /**
     * 答案
     */
    private String answer;

    /**
     * 讲师id
     */
    private Long teacherId;

    /**
     * 讲师名
     */
    private String teacherName;

}
