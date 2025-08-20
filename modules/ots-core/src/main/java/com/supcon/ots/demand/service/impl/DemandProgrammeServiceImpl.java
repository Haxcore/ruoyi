package com.supcon.ots.demand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.demand.domain.DemandProgramme;
import com.supcon.ots.demand.domain.bo.DemandProgrammeBo;
import com.supcon.ots.demand.domain.vo.DemandProgrammeVo;
import com.supcon.ots.demand.mapper.DemandProgrammeMapper;
import com.supcon.ots.demand.service.IDemandProgrammeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 需求方案Service业务层处理
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@RequiredArgsConstructor
@Service
public class DemandProgrammeServiceImpl implements IDemandProgrammeService {

    private final DemandProgrammeMapper baseMapper;

    /**
     * 查询需求方案
     */
    @Override
    public DemandProgrammeVo queryById(Long programmeId){
        return baseMapper.selectVoById(programmeId);
    }

    /**
     * 查询需求方案列表
     */
    @Override
    public TableDataInfo<DemandProgrammeVo> queryPageList(DemandProgrammeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DemandProgramme> lqw = buildQueryWrapper(bo);
        Page<DemandProgrammeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询需求方案列表
     */
    @Override
    public List<DemandProgrammeVo> queryList(DemandProgrammeBo bo) {
        LambdaQueryWrapper<DemandProgramme> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DemandProgramme> buildQueryWrapper(DemandProgrammeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DemandProgramme> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getProgrammeName()), DemandProgramme::getProgrammeName, bo.getProgrammeName());
        lqw.between(params.get("beginProgrammeTime") != null && params.get("endProgrammeTime") != null,
            DemandProgramme::getProgrammeTime ,params.get("beginProgrammeTime"), params.get("endProgrammeTime"));
        lqw.like(bo.getProgrammePerson() != null, DemandProgramme::getProgrammePerson, bo.getProgrammePerson());
        return lqw;
    }

    /**
     * 新增需求方案
     */
    @Override
    public Boolean insertByBo(DemandProgrammeBo bo) {
        DemandProgramme add = MapstructUtils.convert(bo, DemandProgramme.class);
        add.setProgrammePerson(LoginHelper.getUserId());
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setProgrammeId(add.getProgrammeId());
        }
        return flag;
    }

    /**
     * 修改需求方案
     */
    @Override
    public Boolean updateByBo(DemandProgrammeBo bo) {
        DemandProgramme update = MapstructUtils.convert(bo, DemandProgramme.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DemandProgramme entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除需求方案
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
