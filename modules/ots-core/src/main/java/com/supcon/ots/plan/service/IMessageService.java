package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.vo.MessageVo;

import java.util.Collection;
import java.util.List;

/**
 * 消息Service接口
 *
 * @author 张卫东
 * @date 2024-04-18
 */
public interface IMessageService {

    /**
     * 查询消息
     */
    MessageVo queryById(Long messageId);

    /**
     * 查询消息列表
     */
    TableDataInfo<MessageVo> queryPageList(String status, PageQuery pageQuery);

    /**
     * 查询消息列表
     */
    List<MessageVo> queryList(String status);
//
//    /**
//     * 修改消息
//     */
//    Boolean updateByBo(MessageBo bo);

    /**
     * 校验并批量删除消息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 消息设置已读
     * @param messageId
     * @return
     */
    Boolean read(Long messageId);

    Boolean readAll();
}
