package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.ProjectFocusBo;
import com.supcon.ots.develop.domain.vo.ProjectFocusVo;

import java.util.Collection;
import java.util.List;

/**
 * 项目重点说明Service接口
 *
 * @author 张卫东
 * @date 2024-06-08
 */
public interface IProjectFocusService {

    /**
     * 查询项目重点说明
     */
    ProjectFocusVo queryById(Long projectFocusId);

    /**
     * 查询项目重点说明列表
     */
    TableDataInfo<ProjectFocusVo> queryPageList(Long projectId, PageQuery pageQuery);

    /**
     * 查询项目重点说明列表
     */
    List<ProjectFocusVo> queryList(ProjectFocusBo bo);

    /**
     * 新增项目重点说明
     */
    Boolean insertByBo(ProjectFocusBo bo);

    /**
     * 修改项目重点说明
     */
    Boolean updateByBo(ProjectFocusBo bo);

    /**
     * 校验并批量删除项目重点说明信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
