package com.supcon.ots.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.MonthlyEntry;
import com.supcon.ots.plan.domain.bo.MonthlyEntryBo;
import com.supcon.ots.plan.domain.vo.MonthlyEntryVo;
import com.supcon.ots.plan.mapper.MonthlyEntryMapper;
import com.supcon.ots.plan.service.IMonthlyEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 月度报名Service业务层处理
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@RequiredArgsConstructor
@Service
public class MonthlyEntryServiceImpl implements IMonthlyEntryService {

    private final MonthlyEntryMapper baseMapper;

    /**
     * 查询月度报名
     */
    @Override
    public MonthlyEntryVo queryById(Long entryId){
        return baseMapper.selectVoById(entryId);
    }

    /**
     * 查询月度报名列表
     */
    @Override
    public TableDataInfo<MonthlyEntryVo> queryPageList(MonthlyEntryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<MonthlyEntry> lqw = buildQueryWrapper(bo);
        Page<MonthlyEntryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询月度报名列表
     */
    @Override
    public List<MonthlyEntryVo> queryList(MonthlyEntryBo bo) {
        LambdaQueryWrapper<MonthlyEntry> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<MonthlyEntry> buildQueryWrapper(MonthlyEntryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<MonthlyEntry> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotBlank(bo.getMonth())) {
            lqw.eq(MonthlyEntry::getYear, bo.getMonth().substring(0, 4));
            lqw.eq(MonthlyEntry::getMonth, Integer.parseInt(bo.getMonth().substring(5)));
        }
        return lqw;
    }

    /**
     * 新增月度报名
     */
    @Override
    public Boolean insertByBo(MonthlyEntryBo bo) {
        MonthlyEntry add = MapstructUtils.convert(bo, MonthlyEntry.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEntryId(add.getEntryId());
        }
        return flag;
    }

    /**
     * 修改月度报名
     */
    @Override
    public Boolean updateByBo(MonthlyEntryBo bo) {
        MonthlyEntry update = MapstructUtils.convert(bo, MonthlyEntry.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(MonthlyEntry entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除月度报名
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
