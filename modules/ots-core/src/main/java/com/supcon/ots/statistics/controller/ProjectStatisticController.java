package com.supcon.ots.statistics.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticInfoVo;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticVo;
import com.supcon.ots.statistics.domain.vo.StatisticData;
import com.supcon.ots.statistics.service.IProjectStatisticService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *培训项目统计
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/projectStatistic")
public class ProjectStatisticController {

    private final IProjectStatisticService projectStatisticService;

    /**
     * 获取项目统计数据
     * @param year 年份
     * @return
     */
    @GetMapping("/getStatisticData")
    @SaCheckPermission("ots:projectStatistic:statisticData")
    public R<StatisticData> getStatisticData(@RequestParam(required = false) String year) {
        return R.ok(projectStatisticService.getStatisticData(year));
    }

    /**
     * 获取年份
     * @return
     */
    @GetMapping("/getYears")
    @SaCheckPermission("ots:projectStatistic:statisticData")
    public R<List<String>> getYears() {
        return R.ok(projectStatisticService.getYears());
    }

    /**
     * 获取培训项目统计表
     * @param year 年份
     */
    @GetMapping("/getForm")
    @SaCheckPermission("ots:projectStatistic:form")
    public TableDataInfo<ProjectStatisticVo> getProjectStatistic(@RequestParam(required = false) String year, PageQuery pageQuery) {
        return projectStatisticService.getProjectStatistic(pageQuery, year);
    }

    /**
     * 获取培训项目统计详情
     */
    @GetMapping("/getDetailById")
    @SaCheckPermission("ots:projectStatistic:formInfo")
    public TableDataInfo<ProjectStatisticInfoVo> getDetailById(@NotNull(message = "项目id不能为空") @RequestParam Long id, PageQuery pageQuery) {
        return projectStatisticService.getProjectStatisticInfo(id, pageQuery);
    }
}
