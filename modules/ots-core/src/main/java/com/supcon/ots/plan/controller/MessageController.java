package com.supcon.ots.plan.controller;

import com.supcon.common.core.domain.R;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.plan.domain.vo.MessageVo;
import com.supcon.ots.plan.service.IMessageService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 消息
 *
 * @author 张卫东
 * @date 2024-04-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/message")
public class MessageController extends BaseController {

    private final IMessageService messageService;

    /**
     * 查询消息列表
     */
    @GetMapping("/list")
    public R<List<MessageVo>> list(String status) {
        return R.ok(messageService.queryList(status));
    }

    /**
     * 获取消息详细信息
     *
     * @param messageId 主键
     */
    @GetMapping("/{messageId}")
    public R<MessageVo> getInfo(@NotNull(message = "主键不能为空")
                                @PathVariable Long messageId) {
        return R.ok(messageService.queryById(messageId));
    }

    /**
     * 已读消息
     */
    @Log(title = "消息", businessType = BusinessType.UPDATE)
    @PutMapping("/{messageId}")
    public R<Void> read(@PathVariable Long messageId) {
        return toAjax(messageService.read(messageId));
    }

    /**
     * 全部已读消息
     */
    @Log(title = "消息", businessType = BusinessType.UPDATE)
    @PutMapping("readAll")
    public R<Void> readAll() {
        return toAjax(messageService.readAll());
    }

    /**
     * 删除消息
     *
     * @param messageIds 主键串
     */
    @Log(title = "消息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{messageIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] messageIds) {
        return toAjax(messageService.deleteWithValidByIds(List.of(messageIds), true));
    }
}
