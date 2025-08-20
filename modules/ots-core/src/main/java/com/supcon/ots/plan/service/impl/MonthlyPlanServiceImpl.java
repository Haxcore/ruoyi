package com.supcon.ots.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.plan.domain.MonthlyPlan;
import com.supcon.ots.plan.domain.bo.MonthlyPlanBo;
import com.supcon.ots.plan.domain.vo.MonthlyPlanVo;
import com.supcon.ots.plan.mapper.MonthlyPlanMapper;
import com.supcon.ots.plan.service.IMonthlyPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 月度计划Service业务层处理
 *
 * @author 张卫东
 * @date 2024-04-23
 */
@RequiredArgsConstructor
@Service
public class MonthlyPlanServiceImpl implements IMonthlyPlanService {

    private final MonthlyPlanMapper baseMapper;

    private final ApprovalService approvalService;

    /**
     * 查询月度计划
     */
    @Override
    public MonthlyPlanVo queryById(Long planId) {
        return baseMapper.selectVoById(planId);
    }

    /**
     * 查询月度计划列表
     */
    @Override
    public TableDataInfo<MonthlyPlanVo> queryPageList(MonthlyPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<MonthlyPlan> lqw = buildQueryWrapper(bo);
        Page<MonthlyPlanVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询月度计划列表
     */
    @Override
    public List<MonthlyPlanVo> queryList(MonthlyPlanBo bo) {
        LambdaQueryWrapper<MonthlyPlan> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<MonthlyPlan> buildQueryWrapper(MonthlyPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<MonthlyPlan> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotBlank(bo.getPlanMonth())) {
            lqw.eq(MonthlyPlan::getPlanYear, bo.getPlanMonth().substring(0, 4));
            lqw.eq(MonthlyPlan::getPlanMonth, Integer.parseInt(bo.getPlanMonth().substring(5)));
        }
        return lqw;
    }

    /**
     * 新增月度计划
     */
    @Override
    public Boolean insertByBo(MonthlyPlanBo bo) {
        MonthlyPlan add = MapstructUtils.convert(bo, MonthlyPlan.class);
        add.setWriterId(LoginHelper.getUserId());
        Long count = baseMapper.selectCount(
            Wrappers.<MonthlyPlan>lambdaQuery()
                .eq(MonthlyPlan::getPlanMonth, bo.getPlanMonth())
                .eq(MonthlyPlan::getPlanYear, bo.getPlanYear())
        );
        if (count > 0) {
            throw new BaseException("本月月度计划已存在");
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            MonthlyPlan monthlyPlan = baseMapper.selectById(add.getPlanId());
            approvalService.initiateApproval(monthlyPlan.getFormId(), monthlyPlan.getPlanId());
        }
        return flag;
    }

    /**
     * 修改月度计划
     */
    @Override
    public Boolean updateByBo(MonthlyPlanBo bo) {
        MonthlyPlan update = MapstructUtils.convert(bo, MonthlyPlan.class);
        return baseMapper.updateById(update) > 0;
    }


    /**
     * 批量删除月度计划
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
