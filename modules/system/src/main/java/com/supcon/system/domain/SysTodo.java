package com.supcon.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 待办信息对象 ots_todo
 *
 * @author 张卫东
 * @date 2024-05-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_todo")
public class SysTodo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "todo_id")
    private Long todoId;

    /**
     * 待办人id
     */
    private Long userId;

    /**
     * 待办名称
     */
    private String todoName;

    /**
     * 待办内容
     */
    private String todoContent;

    /**
     * 0
     */
    private String todoType;

    /**
     * 路由地址
     */
    private String router;

    /**
     * 0未处理 1已处理
     */
    private String status;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
