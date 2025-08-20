package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.ProjectImprovementListBo;
import com.supcon.ots.develop.domain.vo.ProjectImprovementListVo;

import java.util.Collection;
import java.util.List;

/**
 * 项目改善清单Service接口
 *
 * @author 张卫东
 * @date 2024-06-08
 */
public interface IProjectImprovementListService {

    /**
     * 查询项目改善清单
     */
    ProjectImprovementListVo queryById(Long projectImprovementId);

    /**
     * 查询项目改善清单列表
     */
    TableDataInfo<ProjectImprovementListVo> queryPageList(Long projectId, PageQuery pageQuery);

    /**
     * 查询项目改善清单列表
     */
    List<ProjectImprovementListVo> queryList(ProjectImprovementListBo bo);

    /**
     * 新增项目改善清单
     */
    Boolean insertByBo(ProjectImprovementListBo bo);

    /**
     * 修改项目改善清单
     */
    Boolean updateByBo(ProjectImprovementListBo bo);

    /**
     * 校验并批量删除项目改善清单信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
