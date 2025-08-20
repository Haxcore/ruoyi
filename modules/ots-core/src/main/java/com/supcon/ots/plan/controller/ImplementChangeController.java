package com.supcon.ots.plan.controller;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.ProjectImplementChangeSearchBo;
import com.supcon.ots.plan.domain.vo.ProjectChangeVo;
import com.supcon.ots.plan.service.IImplementChangeService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 项目实施变更
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/implementChange")
public class ImplementChangeController {

    private final IImplementChangeService implementChangeService;

    /**
     * 项目实施变更列表
     * @param bo
     * @param pageQuery
     * @return
     */
//    @SaCheckPermission("ots:deptEntry:list")
    @GetMapping("/list")
    public TableDataInfo<ProjectChangeVo> list(ProjectImplementChangeSearchBo bo, PageQuery pageQuery) {
        return implementChangeService.queryPageList(bo, pageQuery);
    }

}
