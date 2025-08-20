package com.supcon.ots.develop.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 问卷记录对象 ots_answer_record
 *
 * @author ZhangWeiDong
 * @date 2024-09-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_answer_record")
public class AnswerRecord extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录id
     */
    @TableId(value = "record_id")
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
     * 答案
     */
    private String answer;

    /**
     * 讲师id
     */
    private Long teacherId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
