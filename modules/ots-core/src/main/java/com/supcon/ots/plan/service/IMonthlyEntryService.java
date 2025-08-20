package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.MonthlyEntryBo;
import com.supcon.ots.plan.domain.vo.MonthlyEntryVo;

import java.util.Collection;
import java.util.List;

/**
 * 月度报名Service接口
 *
 * @author 张卫东
 * @date 2024-05-16
 */
public interface IMonthlyEntryService {

    /**
     * 查询月度报名
     */
    MonthlyEntryVo queryById(Long entryId);

    /**
     * 查询月度报名列表
     */
    TableDataInfo<MonthlyEntryVo> queryPageList(MonthlyEntryBo bo, PageQuery pageQuery);

    /**
     * 查询月度报名列表
     */
    List<MonthlyEntryVo> queryList(MonthlyEntryBo bo);

    /**
     * 新增月度报名
     */
    Boolean insertByBo(MonthlyEntryBo bo);

    /**
     * 修改月度报名
     */
    Boolean updateByBo(MonthlyEntryBo bo);

    /**
     * 校验并批量删除月度报名信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
