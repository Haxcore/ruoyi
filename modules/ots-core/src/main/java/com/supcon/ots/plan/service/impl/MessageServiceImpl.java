package com.supcon.ots.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.plan.domain.Message;
import com.supcon.ots.plan.domain.vo.MessageVo;
import com.supcon.ots.plan.mapper.MessageMapper;
import com.supcon.ots.plan.service.IMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

/**
 * 消息Service业务层处理
 *
 * @author 张卫东
 * @date 2024-04-18
 */
@RequiredArgsConstructor
@Service
public class MessageServiceImpl implements IMessageService {

    private final MessageMapper baseMapper;

    /**
     * 查询消息
     */
    @Override
    public MessageVo queryById(Long messageId){
        return baseMapper.selectVoById(messageId);
    }

    /**
     * 查询消息列表
     */
    @Override
    public TableDataInfo<MessageVo> queryPageList(String status, PageQuery pageQuery) {
        LambdaQueryWrapper<Message> lqw = Wrappers.<Message>lambdaQuery()
            .eq(StringUtils.isNotBlank(status), Message::getStatus, status)
            .eq(Message::getReceptionUserId, LoginHelper.getUserId());
        Page<MessageVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询消息列表
     */
    @Override
    public List<MessageVo> queryList(String status) {
        LambdaQueryWrapper<Message> lqw = Wrappers.<Message>lambdaQuery()
            .eq(StringUtils.isNotBlank(status), Message::getStatus, status)
            .eq(Message::getReceptionUserId, LoginHelper.getUserId())
            .orderByAsc(Message::getStatus)
            .orderByDesc(Message::getCreateTime);
        return baseMapper.selectVoList(lqw);
    }

//    /**
//     * 修改消息
//     */
//    @Override
//    public Boolean updateByBo(MessageBo bo) {
//        Message update = MapstructUtils.convert(bo, Message.class);
//        return baseMapper.updateById(update) > 0;
//    }

    /**
     * 批量删除消息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 消息设置已读
     *
     * @param messageId
     * @return
     */
    @Override
    public Boolean read(Long messageId) {
        return baseMapper.update(
            Wrappers.<Message>lambdaUpdate()
                .set(Message::getStatus, "1")
                .eq(Message::getMessageId, messageId)
        ) > 0;
    }

    @Override
    public Boolean readAll() {
        return baseMapper.update(
            Wrappers.<Message>lambdaUpdate()
                .set(Message::getStatus, "1")
                .eq(Message::getReceptionUserId, LoginHelper.getUserId())
        ) > 0;
    }
}
