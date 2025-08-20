package com.supcon.ots.demand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.demand.domain.DemandRecord;
import com.supcon.ots.demand.domain.bo.DemandRecordBo;
import com.supcon.ots.demand.domain.vo.DemandRecordVo;
import com.supcon.ots.demand.mapper.DemandRecordMapper;
import com.supcon.ots.demand.service.IDemandRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 调研记录Service业务层处理
 *
 * @author 张卫东
 * @date 2024-04-19
 */
@RequiredArgsConstructor
@Service
public class DemandRecordServiceImpl implements IDemandRecordService {

    private final DemandRecordMapper baseMapper;

    /**
     * 查询调研记录
     */
    @Override
    public DemandRecordVo queryById(Long recordId){
        return baseMapper.selectVoById(recordId);
    }

    /**
     * 查询调研记录列表
     */
    @Override
    public TableDataInfo<DemandRecordVo> queryPageList(DemandRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DemandRecord> lqw = buildQueryWrapper(bo);
        Page<DemandRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询调研记录列表
     */
    @Override
    public List<DemandRecordVo> queryList(DemandRecordBo bo) {
        LambdaQueryWrapper<DemandRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DemandRecord> buildQueryWrapper(DemandRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DemandRecord> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getRecordName()), DemandRecord::getRecordName, bo.getRecordName());
        lqw.like(StringUtils.isNotBlank(bo.getRecordPlace()), DemandRecord::getRecordPlace, bo.getRecordPlace());
        lqw.between(params.get("beginRecordTime") != null && params.get("endRecordTime") != null,
            DemandRecord::getRecordTime ,params.get("beginRecordTime"), params.get("endRecordTime"));
        lqw.eq(bo.getRecordPerson() != null, DemandRecord::getRecordPerson, bo.getRecordPerson());
        return lqw;
    }

    /**
     * 新增调研记录
     */
    @Override
    public Boolean insertByBo(DemandRecordBo bo) {
        DemandRecord add = MapstructUtils.convert(bo, DemandRecord.class);
        add.setRecordPerson(LoginHelper.getUserId());
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setRecordId(add.getRecordId());
        }
        return flag;
    }

    /**
     * 修改调研记录
     */
    @Override
    public Boolean updateByBo(DemandRecordBo bo) {
        DemandRecord update = MapstructUtils.convert(bo, DemandRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DemandRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除调研记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
