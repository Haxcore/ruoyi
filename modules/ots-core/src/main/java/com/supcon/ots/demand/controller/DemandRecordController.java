package com.supcon.ots.demand.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.demand.domain.bo.DemandRecordBo;
import com.supcon.ots.demand.domain.vo.DemandRecordVo;
import com.supcon.ots.demand.service.IDemandRecordService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 调研记录
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/demandRecord")
public class DemandRecordController extends BaseController {

    private final IDemandRecordService demandRecordService;

    /**
     * 查询调研记录列表
     */
    @SaCheckPermission("ots:demandRecord:list")
    @GetMapping("/list")
    public TableDataInfo<DemandRecordVo> list(DemandRecordBo bo, PageQuery pageQuery) {
        return demandRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取调研记录详细信息
     *
     * @param recordId 主键
     */
    @SaCheckPermission("ots:demandRecord:query")
    @GetMapping("/{recordId}")
    public R<DemandRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long recordId) {
        return R.ok(demandRecordService.queryById(recordId));
    }

    /**
     * 新增调研记录
     */
    @SaCheckPermission("ots:demandRecord:add")
    @Log(title = "调研记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DemandRecordBo bo) {
        return toAjax(demandRecordService.insertByBo(bo));
    }

    /**
     * 修改调研记录
     */
    @SaCheckPermission("ots:demandRecord:edit")
    @Log(title = "调研记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DemandRecordBo bo) {
        return toAjax(demandRecordService.updateByBo(bo));
    }

    /**
     * 删除调研记录
     *
     * @param recordIds 主键串
     */
    @SaCheckPermission("ots:demandRecord:remove")
    @Log(title = "调研记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{recordIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] recordIds) {
        return toAjax(demandRecordService.deleteWithValidByIds(List.of(recordIds), true));
    }
}
