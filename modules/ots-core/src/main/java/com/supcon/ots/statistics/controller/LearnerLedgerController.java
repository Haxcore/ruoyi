package com.supcon.ots.statistics.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerInfoVo;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerVo;
import com.supcon.ots.statistics.service.ILearnerLedgerService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/learnerLedger")
public class LearnerLedgerController extends BaseController {

    private final ILearnerLedgerService learnerLedgerService;

    /**
     *  查询学员台账列表
     * @param name
     * @param pageQuery
     * @return
     */
    @GetMapping("/getLearnerLedgerForm")
    @SaCheckPermission("ots:learnerLedger:form")
    public TableDataInfo<LearnerLedgerVo> getLearnerLedgerForm(@RequestParam(required = false) String name, PageQuery pageQuery) {
        return learnerLedgerService.getLearnerLedgerForm(name, pageQuery);
    }

    /**
     * 查询学员台账详情列表
     * @param id
     * @param pageQuery
     * @return
     */
    @GetMapping("/getLearnerLedgerDetailsById")
    @SaCheckPermission("ots:learnerLedger:Info")
    public TableDataInfo<LearnerLedgerInfoVo> getLearnerLedgerDetailsById(@RequestParam Long id, PageQuery pageQuery) {
        return learnerLedgerService.getLearnerLedgerDetailsById(id, pageQuery);
    }

}
