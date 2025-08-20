package com.supcon.ots.plan.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 消息对象 ots_message
 *
 * @author 张卫东
 * @date 2024-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ots_message")
public class Message extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 消息id
     */
    @TableId(value = "message_id")
    private Long messageId;

    /**
     * 消息名称
     */
    private String messageName;

    /**
     * 消息内容
     */
    private String messageContent;

    /**
     * 消息路由
     */
    private String route;

    /**
     * 消息状态 0未读 1已读
     */
    private String status;

    /**
     * 接收人id
     */
    private Long receptionUserId;

    /**
     * 消息类型
     */
    private String messageType;

    /**
     * 对象id
     */
    private Long objectId;

    /**
     * 0未删除 2已删除
     */
    @TableLogic
    private String delFlag;


}
