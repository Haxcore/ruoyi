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
import com.supcon.ots.demand.domain.bo.DemandReportBo;
import com.supcon.ots.demand.domain.vo.DemandReportVo;
import com.supcon.ots.demand.service.IDemandReportService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 需求报告
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/demandReport")
public class DemandReportController extends BaseController {

    private final IDemandReportService demandReportService;

    /**
     * 查询需求报告列表
     */
    @SaCheckPermission("ots:demandReport:list")
    @GetMapping("/list")
    public TableDataInfo<DemandReportVo> list(DemandReportBo bo, PageQuery pageQuery) {
        return demandReportService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取需求报告详细信息
     *
     * @param reportId 主键
     */
    @SaCheckPermission("ots:demandReport:query")
    @GetMapping("/{reportId}")
    public R<DemandReportVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long reportId) {
        return R.ok(demandReportService.queryById(reportId));
    }

    /**
     * 新增需求报告
     */
    @SaCheckPermission("ots:demandReport:add")
    @Log(title = "需求报告", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DemandReportBo bo) {
        return toAjax(demandReportService.insertByBo(bo));
    }

    /**
     * 修改需求报告
     */
    @SaCheckPermission("ots:demandReport:edit")
    @Log(title = "需求报告", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DemandReportBo bo) {
        return toAjax(demandReportService.updateByBo(bo));
    }

    /**
     * 删除需求报告
     *
     * @param reportIds 主键串
     */
    @SaCheckPermission("ots:demandReport:remove")
    @Log(title = "需求报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{reportIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] reportIds) {
        return toAjax(demandReportService.deleteWithValidByIds(List.of(reportIds), true));
    }
}
