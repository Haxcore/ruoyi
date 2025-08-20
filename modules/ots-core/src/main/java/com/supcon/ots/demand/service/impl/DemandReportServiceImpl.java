package com.supcon.ots.demand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.demand.domain.DemandReport;
import com.supcon.ots.demand.domain.bo.DemandReportBo;
import com.supcon.ots.demand.domain.vo.DemandReportVo;
import com.supcon.ots.demand.mapper.DemandReportMapper;
import com.supcon.ots.demand.service.IDemandReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 需求报告Service业务层处理
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@RequiredArgsConstructor
@Service
public class DemandReportServiceImpl implements IDemandReportService {

    private final DemandReportMapper baseMapper;

    /**
     * 查询需求报告
     */
    @Override
    public DemandReportVo queryById(Long reportId){
        return baseMapper.selectVoById(reportId);
    }

    /**
     * 查询需求报告列表
     */
    @Override
    public TableDataInfo<DemandReportVo> queryPageList(DemandReportBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DemandReport> lqw = buildQueryWrapper(bo);
        Page<DemandReportVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询需求报告列表
     */
    @Override
    public List<DemandReportVo> queryList(DemandReportBo bo) {
        LambdaQueryWrapper<DemandReport> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DemandReport> buildQueryWrapper(DemandReportBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DemandReport> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getReportName()), DemandReport::getReportName, bo.getReportName());
        lqw.between(params.get("beginReportTime") != null && params.get("endReportTime") != null,
            DemandReport::getReportTime ,params.get("beginReportTime"), params.get("endReportTime"));
        lqw.like(bo.getReportPerson() != null, DemandReport::getReportPerson, bo.getReportPerson());
        return lqw;
    }

    /**
     * 新增需求报告
     */
    @Override
    public Boolean insertByBo(DemandReportBo bo) {
        DemandReport add = MapstructUtils.convert(bo, DemandReport.class);
        add.setReportPerson(LoginHelper.getUserId());
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setReportId(add.getReportId());
        }
        return flag;
    }

    /**
     * 修改需求报告
     */
    @Override
    public Boolean updateByBo(DemandReportBo bo) {
        DemandReport update = MapstructUtils.convert(bo, DemandReport.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DemandReport entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除需求报告
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
