package com.supcon.ots.plan.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.core.validate.AddGroup;
import com.supcon.common.core.validate.EditGroup;
import com.supcon.common.excel.utils.ExcelUtil;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.plan.domain.bo.MonthlyPlanBo;
import com.supcon.ots.plan.domain.vo.MonthlyPlanVo;
import com.supcon.ots.plan.service.IMonthlyPlanService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 月度计划
 *
 * @author 张卫东
 * @date 2024-04-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/monthlyPlan")
public class MonthlyPlanController extends BaseController {

    private final IMonthlyPlanService monthlyPlanService;

    /**
     * 查询月度计划列表
     */
    @SaCheckPermission("ots:monthlyPlan:list")
    @GetMapping("/list")
    public TableDataInfo<MonthlyPlanVo> list(MonthlyPlanBo bo, PageQuery pageQuery) {
        return monthlyPlanService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出月度计划列表
     */
    @SaCheckPermission("ots:monthlyPlan:export")
    @Log(title = "月度计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(MonthlyPlanBo bo, HttpServletResponse response) {
        List<MonthlyPlanVo> list = monthlyPlanService.queryList(bo);
        ExcelUtil.exportExcel(list, "月度计划", MonthlyPlanVo.class, response);
    }

    /**
     * 获取月度计划详细信息
     *
     * @param planId 主键
     */
    @SaCheckPermission("ots:monthlyPlan:query")
    @GetMapping("/{planId}")
    public R<MonthlyPlanVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long planId) {
        return R.ok(monthlyPlanService.queryById(planId));
    }

    /**
     * 新增月度计划
     */
    @SaCheckPermission("ots:monthlyPlan:add")
    @Log(title = "月度计划", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody MonthlyPlanBo bo) {
        return toAjax(monthlyPlanService.insertByBo(bo));
    }

    /**
     * 修改月度计划
     */
    @SaCheckPermission("ots:monthlyPlan:edit")
    @Log(title = "月度计划", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody MonthlyPlanBo bo) {
        return toAjax(monthlyPlanService.updateByBo(bo));
    }

    /**
     * 删除月度计划
     *
     * @param planIds 主键串
     */
    @SaCheckPermission("ots:monthlyPlan:remove")
    @Log(title = "月度计划", businessType = BusinessType.DELETE)
    @DeleteMapping("/{planIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] planIds) {
        return toAjax(monthlyPlanService.deleteWithValidByIds(List.of(planIds), true));
    }
}
