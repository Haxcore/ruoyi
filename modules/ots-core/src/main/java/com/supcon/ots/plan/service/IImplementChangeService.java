package com.supcon.ots.plan.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.ProjectImplementChangeSearchBo;
import com.supcon.ots.plan.domain.vo.ProjectChangeVo;

public interface IImplementChangeService {
    /**
     * 查询项目变更列表
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<ProjectChangeVo> queryPageList(ProjectImplementChangeSearchBo bo, PageQuery pageQuery);
}
