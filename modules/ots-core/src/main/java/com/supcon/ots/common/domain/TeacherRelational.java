package com.supcon.ots.common.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 讲师关联对象 ots_teacher_relational
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Data
@TableName("ots_teacher_relational")
public class TeacherRelational {
    /**
     * 对象id
     */
    @TableId(type = IdType.INPUT)
    private Long objectId;

    /**
     * 讲师id
     */
    private Long teacherId;


}
