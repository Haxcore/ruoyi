package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.Message;
import com.supcon.ots.plan.domain.vo.MessageVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 消息Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-18
 */
@Mapper
public interface MessageMapper extends BaseMapperPlus<Message, MessageVo> {

}
