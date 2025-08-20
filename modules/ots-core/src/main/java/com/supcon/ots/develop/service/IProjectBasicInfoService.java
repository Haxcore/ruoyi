package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.ProjectBasicInfoSearchBo;
import com.supcon.ots.develop.domain.bo.ProjectDemandModifyBo;
import com.supcon.ots.develop.domain.vo.ProjectBasicInfoVo;

/**
 * 项目基础信息Service接口
 *
 * @author 张卫东
 * @date 2024-05-23
 */
public interface IProjectBasicInfoService {

    /**
     * 查询项目基础信息
     */
    ProjectBasicInfoVo queryById(Long projectId);

    /**
     * 查询项目基础信息列表
     */
    TableDataInfo<ProjectBasicInfoVo> queryPageList(ProjectBasicInfoSearchBo bo, PageQuery pageQuery);

    /**
     * 保存项目需求
     * @param bo
     * @return
     */
    Boolean modifyProjectDemand(ProjectDemandModifyBo bo);

}
