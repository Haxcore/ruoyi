package com.supcon.ots.develop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.ProjectFocus;
import com.supcon.ots.develop.domain.ProjectOutline;
import com.supcon.ots.develop.domain.bo.ProjectFocusBo;
import com.supcon.ots.develop.domain.vo.ProjectBasicInfoVo;
import com.supcon.ots.develop.domain.vo.ProjectFocusVo;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.supcon.ots.develop.mapper.ProjectFocusMapper;
import com.supcon.ots.develop.mapper.ProjectOutlineMapper;
import com.supcon.ots.develop.service.IProjectFocusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 项目重点说明Service业务层处理
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@RequiredArgsConstructor
@Service
public class ProjectFocusServiceImpl implements IProjectFocusService {

    private final ProjectFocusMapper baseMapper;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    private final ProjectOutlineMapper projectOutlineMapper;

    /**
     * 查询项目重点说明
     */
    @Override
    public ProjectFocusVo queryById(Long projectFocusId){
        return baseMapper.selectVoById(projectFocusId);
    }

    /**
     * 查询项目重点说明列表
     */
    @Override
    public TableDataInfo<ProjectFocusVo> queryPageList(Long projectId, PageQuery pageQuery) {
        LambdaQueryWrapper<ProjectFocus> lqw = Wrappers.<ProjectFocus>lambdaQuery()
            .eq(ProjectFocus::getProjectId, projectId);
        Page<ProjectFocusVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询项目重点说明列表
     */
    @Override
    public List<ProjectFocusVo> queryList(ProjectFocusBo bo) {
        LambdaQueryWrapper<ProjectFocus> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ProjectFocus> buildQueryWrapper(ProjectFocusBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ProjectFocus> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getProjectId() != null, ProjectFocus::getProjectId, bo.getProjectId());
        lqw.eq(StringUtils.isNotBlank(bo.getExplain()), ProjectFocus::getExplain, bo.getExplain());
        return lqw;
    }

    /**
     * 新增项目重点说明
     */
    @Override
    public Boolean insertByBo(ProjectFocusBo bo) {
        Long projectOutlineId = bo.getProjectOutlineId();
        ProjectOutline projectOutline = projectOutlineMapper.selectById(projectOutlineId);
        if (StringUtils.isBlank(projectOutline.getProjectDemandType())) {
            throw new BaseException("请完善项目大纲需求方式");
        }
        if (StringUtils.isBlank(projectOutline.getSituationOverview())) {
            throw new BaseException("请完善项目大纲情况概述");
        }

        ProjectFocus add = MapstructUtils.convert(bo, ProjectFocus.class);
        ProjectBasicInfoVo projectBasicInfoVo = projectBasicInfoMapper.selectVoById(bo.getProjectId());
        add.setProjectName(projectBasicInfoVo.getProjectName());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setProjectFocusId(add.getProjectFocusId());
        }
        return flag;
    }

    /**
     * 修改项目重点说明
     */
    @Override
    public Boolean updateByBo(ProjectFocusBo bo) {
        ProjectFocus update = MapstructUtils.convert(bo, ProjectFocus.class);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 批量删除项目重点说明
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
