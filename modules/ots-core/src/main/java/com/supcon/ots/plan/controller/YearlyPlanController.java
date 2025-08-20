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
import com.supcon.ots.plan.domain.bo.YearlyPlanBo;
import com.supcon.ots.plan.domain.vo.YearlyPlanVo;
import com.supcon.ots.plan.service.IYearlyPlanService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 年度计划
 *
 * @author 张卫东
 * @date 2024-03-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/yearlyPlan")
public class YearlyPlanController extends BaseController {

    private final IYearlyPlanService yearlyPlanService;

    /**
     * 查询年度计划列表
     */
    @SaCheckPermission("ots:yearlyPlan:list")
    @GetMapping("/list")
    public TableDataInfo<YearlyPlanVo> list(YearlyPlanBo bo, PageQuery pageQuery) {
        return yearlyPlanService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出年度计划列表
     */
    @SaCheckPermission("ots:yearlyPlan:export")
    @Log(title = "年度计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(YearlyPlanBo bo, HttpServletResponse response) {
        List<YearlyPlanVo> list = yearlyPlanService.queryList(bo);
        ExcelUtil.exportExcel(list, "年度计划", YearlyPlanVo.class, response);
    }

    /**
     * 获取年度计划详细信息
     *
     * @param planId 主键
     */
    @SaCheckPermission("ots:yearlyPlan:query")
    @GetMapping("/{planId}")
    public R<YearlyPlanVo> getInfo(@NotNull(message = "主键不能为空")
                                   @PathVariable Long planId) {
        return R.ok(yearlyPlanService.queryById(planId));
    }

    /**
     * 根据年份获取项目信息详细信息
     *
     * @param PlanYear 主键
     */
    @SaCheckPermission("ots:yearlyPlan:queryByYear")
    @GetMapping("/info/{PlanYear}")
    public R<YearlyPlanVo> getYearPlanInfo(@NotNull(message = "计划年份不能为空")
                                    @PathVariable String PlanYear) {
        return R.ok(yearlyPlanService.queryByYear(PlanYear));
    }

    /**
     * 新增年度计划
     */
    @SaCheckPermission("ots:yearlyPlan:add")
    @Log(title = "年度计划", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody YearlyPlanBo bo) {
        return toAjax(yearlyPlanService.insertByBo(bo));
    }

    /**
     * 修改年度计划
     */
    @SaCheckPermission("ots:yearlyPlan:edit")
    @Log(title = "年度计划", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody YearlyPlanBo bo) {
        return toAjax(yearlyPlanService.updateByBo(bo));
    }

    /**
     * 删除年度计划
     *
     * @param planIds 主键串
     */
    @SaCheckPermission("ots:yearlyPlan:remove")
    @Log(title = "年度计划", businessType = BusinessType.DELETE)
    @DeleteMapping("/{planIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] planIds) {
        return toAjax(yearlyPlanService.deleteWithValidByIds(List.of(planIds), true));
    }
}
