package com.supcon.ots.demand.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.demand.domain.bo.DemandReportBo;
import com.supcon.ots.demand.domain.vo.DemandReportVo;

import java.util.Collection;
import java.util.List;

/**
 * 需求报告Service接口
 *
 * @author 张卫东
 * @date 2024-04-19
 */
public interface IDemandReportService {

    /**
     * 查询需求报告
     */
    DemandReportVo queryById(Long reportId);

    /**
     * 查询需求报告列表
     */
    TableDataInfo<DemandReportVo> queryPageList(DemandReportBo bo, PageQuery pageQuery);

    /**
     * 查询需求报告列表
     */
    List<DemandReportVo> queryList(DemandReportBo bo);

    /**
     * 新增需求报告
     */
    Boolean insertByBo(DemandReportBo bo);

    /**
     * 修改需求报告
     */
    Boolean updateByBo(DemandReportBo bo);

    /**
     * 校验并批量删除需求报告信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
