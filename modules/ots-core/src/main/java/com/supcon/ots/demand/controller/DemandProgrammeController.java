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
import com.supcon.ots.demand.domain.bo.DemandProgrammeBo;
import com.supcon.ots.demand.domain.vo.DemandProgrammeVo;
import com.supcon.ots.demand.service.IDemandProgrammeService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 需求方案
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/demandProgramme")
public class DemandProgrammeController extends BaseController {

    private final IDemandProgrammeService demandProgrammeService;

    /**
     * 查询需求方案列表
     */
    @SaCheckPermission("ots:demandProgramme:list")
    @GetMapping("/list")
    public TableDataInfo<DemandProgrammeVo> list(DemandProgrammeBo bo, PageQuery pageQuery) {
        return demandProgrammeService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取需求方案详细信息
     *
     * @param programmeId 主键
     */
    @SaCheckPermission("ots:demandProgramme:query")
    @GetMapping("/{programmeId}")
    public R<DemandProgrammeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long programmeId) {
        return R.ok(demandProgrammeService.queryById(programmeId));
    }

    /**
     * 新增需求方案
     */
    @SaCheckPermission("ots:demandProgramme:add")
    @Log(title = "需求方案", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DemandProgrammeBo bo) {
        return toAjax(demandProgrammeService.insertByBo(bo));
    }

    /**
     * 修改需求方案
     */
    @SaCheckPermission("ots:demandProgramme:edit")
    @Log(title = "需求方案", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DemandProgrammeBo bo) {
        return toAjax(demandProgrammeService.updateByBo(bo));
    }

    /**
     * 删除需求方案
     * @param programmeIds 主键串
     */
    @SaCheckPermission("ots:demandProgramme:remove")
    @Log(title = "需求方案", businessType = BusinessType.DELETE)
    @DeleteMapping("/{programmeIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] programmeIds) {
        return toAjax(demandProgrammeService.deleteWithValidByIds(List.of(programmeIds), true));
    }
}
