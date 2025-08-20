package com.supcon.ots.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.plan.domain.ProjectInfo;
import com.supcon.ots.plan.domain.YearlyPlan;
import com.supcon.ots.plan.domain.bo.YearlyPlanBo;
import com.supcon.ots.plan.domain.vo.YearlyPlanVo;
import com.supcon.ots.plan.mapper.ProjectInfoMapper;
import com.supcon.ots.plan.mapper.YearlyPlanMapper;
import com.supcon.ots.plan.service.IYearlyPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 年度计划Service业务层处理
 *
 * @author wave lau
 * @date 2024-03-27
 */
@RequiredArgsConstructor
@Service
public class YearlyPlanServiceImpl implements IYearlyPlanService {

    private final YearlyPlanMapper baseMapper;

    private final ProjectInfoMapper projectInfoMapper;

    /**
     * 查询年度计划
     */
    @Override
    public YearlyPlanVo queryById(Long planId) {
        return baseMapper.selectVoById(planId);
    }

    /**
     * 查询年度计划列表
     */
    @Override
    public TableDataInfo<YearlyPlanVo> queryPageList(YearlyPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YearlyPlan> lqw = buildQueryWrapper(bo);
        Page<YearlyPlanVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询年度计划列表
     */
    @Override
    public List<YearlyPlanVo> queryList(YearlyPlanBo bo) {
        LambdaQueryWrapper<YearlyPlan> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<YearlyPlan> buildQueryWrapper(YearlyPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<YearlyPlan> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPlanYear()), YearlyPlan::getPlanYear, bo.getPlanYear())
            .eq(StringUtils.isNotBlank(bo.getPlanStatus()), YearlyPlan::getPlanStatus, bo.getPlanStatus())
            .orderByDesc(YearlyPlan::getPlanYear);
        return lqw;
    }

    /**
     * 新增年度计划
     */
    @Override
    public Boolean insertByBo(YearlyPlanBo bo) {
        List<YearlyPlan> yearlyPlans = baseMapper.selectList(
            Wrappers.<YearlyPlan>lambdaQuery()
                .eq(YearlyPlan::getPlanYear, bo.getPlanYear())
        );
        if (CollectionUtils.isNotEmpty(yearlyPlans)) {
            throw new BaseException(String.format("%s年度计划已存在", bo.getPlanYear()));
        }
        YearlyPlan add = MapstructUtils.convert(bo, YearlyPlan.class);
        add.setWriterId(LoginHelper.getUserId());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPlanId(add.getPlanId());
        }
        return flag;
    }

    /**
     * 修改年度计划
     */
    @Override
    public Boolean updateByBo(YearlyPlanBo bo) {
        YearlyPlan update = MapstructUtils.convert(bo, YearlyPlan.class);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 批量删除年度计划
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        projectInfoMapper.delete(
            Wrappers.<ProjectInfo>lambdaUpdate()
                .set(ProjectInfo::getUpdateBy, LoginHelper.getUserId())
                .set(ProjectInfo::getUpdateTime, new Date())
                .in(ProjectInfo::getYearlyPlanId, ids)
        );
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 根据年份获取项目信息详细信息
     *
     * @param planYear
     * @return
     */
    @Override
    public YearlyPlanVo queryByYear(String planYear) {
        return baseMapper.selectVoOne(
            Wrappers.<YearlyPlan>lambdaQuery()
                .eq(YearlyPlan::getPlanYear, planYear)
        );
    }
}
