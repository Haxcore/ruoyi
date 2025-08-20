package com.supcon.ots.plan.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.plan.domain.bo.MonthlyEntryBo;
import com.supcon.ots.plan.domain.vo.MonthlyEntryVo;
import com.supcon.ots.plan.service.IMonthlyEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 月度报名
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/monthlyEntry")
public class MonthlyEntryController extends BaseController {

    private final IMonthlyEntryService monthlyEntryService;

    /**
     * 查询月度报名列表
     */
    @SaCheckPermission("ots:monthlyEntry:list")
    @GetMapping("/list")
    public TableDataInfo<MonthlyEntryVo> list(MonthlyEntryBo bo, PageQuery pageQuery) {
        return monthlyEntryService.queryPageList(bo, pageQuery);
    }
}
