package com.supcon.ots.demand.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.demand.domain.bo.DemandRecordBo;
import com.supcon.ots.demand.domain.vo.DemandRecordVo;

import java.util.Collection;
import java.util.List;

/**
 * 调研记录Service接口
 *
 * @author 张卫东
 * @date 2024-04-19
 */
public interface IDemandRecordService {

    /**
     * 查询调研记录
     */
    DemandRecordVo queryById(Long recordId);

    /**
     * 查询调研记录列表
     */
    TableDataInfo<DemandRecordVo> queryPageList(DemandRecordBo bo, PageQuery pageQuery);

    /**
     * 查询调研记录列表
     */
    List<DemandRecordVo> queryList(DemandRecordBo bo);

    /**
     * 新增调研记录
     */
    Boolean insertByBo(DemandRecordBo bo);

    /**
     * 修改调研记录
     */
    Boolean updateByBo(DemandRecordBo bo);

    /**
     * 校验并批量删除调研记录信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
