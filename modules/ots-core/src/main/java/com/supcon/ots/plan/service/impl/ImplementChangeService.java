package com.supcon.ots.plan.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.plan.domain.bo.ProjectImplementChangeSearchBo;
import com.supcon.ots.plan.domain.vo.ProjectChangeVo;
import com.supcon.ots.plan.mapper.ImplementChangeMapper;
import com.supcon.ots.plan.service.IImplementChangeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ImplementChangeService implements IImplementChangeService {

    private final ImplementChangeMapper implementChangeMapper;

    /**
     * 查询项目变更列表
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<ProjectChangeVo> queryPageList(ProjectImplementChangeSearchBo bo, PageQuery pageQuery) {
        Page<ProjectChangeVo> projectChangeVoPage = implementChangeMapper.selectPageList(pageQuery.build(), bo);
        return TableDataInfo.build(projectChangeVoPage);
    }
}
