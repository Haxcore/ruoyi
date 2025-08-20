package com.supcon.ots.plan.domain.vo;

import com.supcon.ots.plan.domain.Message;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 消息视图对象 ots_message
 *
 * @author 张卫东
 * @date 2024-04-18
 */
@Data
@AutoMapper(target = Message.class)
public class MessageVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 消息id
     */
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
     * 消息状态 0未读 1已读
     */
    private String status;


    private String createTime;

}
