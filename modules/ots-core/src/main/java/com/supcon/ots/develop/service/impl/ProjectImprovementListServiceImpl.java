package com.supcon.ots.develop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.ProjectImprovementList;
import com.supcon.ots.develop.domain.ProjectOutline;
import com.supcon.ots.develop.domain.bo.ProjectImprovementListBo;
import com.supcon.ots.develop.domain.vo.ProjectImprovementListVo;
import com.supcon.ots.develop.mapper.ProjectImprovementListMapper;
import com.supcon.ots.develop.mapper.ProjectOutlineMapper;
import com.supcon.ots.develop.service.IProjectImprovementListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 项目改善清单Service业务层处理
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@RequiredArgsConstructor
@Service
public class ProjectImprovementListServiceImpl implements IProjectImprovementListService {

    private final ProjectImprovementListMapper baseMapper;

    private final ProjectOutlineMapper projectOutlineMapper;

    /**
     * 查询项目改善清单
     */
    @Override
    public ProjectImprovementListVo queryById(Long projectImprovementId){
        return baseMapper.selectVoById(projectImprovementId);
    }

    /**
     * 查询项目改善清单列表
     */
    @Override
    public TableDataInfo<ProjectImprovementListVo> queryPageList(Long projectId, PageQuery pageQuery) {
        LambdaQueryWrapper<ProjectImprovementList> lqw = Wrappers.<ProjectImprovementList>lambdaQuery()
            .eq(ProjectImprovementList::getProjectId, projectId);
        Page<ProjectImprovementListVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询项目改善清单列表
     */
    @Override
    public List<ProjectImprovementListVo> queryList(ProjectImprovementListBo bo) {
        LambdaQueryWrapper<ProjectImprovementList> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ProjectImprovementList> buildQueryWrapper(ProjectImprovementListBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ProjectImprovementList> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getProjectId() != null, ProjectImprovementList::getProjectId, bo.getProjectId());
        lqw.eq(StringUtils.isNotBlank(bo.getImprovementContent()), ProjectImprovementList::getImprovementContent, bo.getImprovementContent());
        lqw.eq(bo.getSubmitter() != null, ProjectImprovementList::getSubmitter, bo.getSubmitter());
        lqw.eq(StringUtils.isNotBlank(bo.getCompletionSituation()), ProjectImprovementList::getCompletionSituation, bo.getCompletionSituation());
        lqw.eq(StringUtils.isNotBlank(bo.getLdSignature()), ProjectImprovementList::getLdSignature, bo.getLdSignature());
        return lqw;
    }

    /**
     * 新增项目改善清单
     */
    @Override
    public Boolean insertByBo(ProjectImprovementListBo bo) {
        Long projectOutlineId = bo.getProjectOutlineId();
        ProjectOutline projectOutline = projectOutlineMapper.selectById(projectOutlineId);
        if (StringUtils.isBlank(projectOutline.getProjectDemandType())) {
            throw new BaseException("请完善项目大纲需求方式");
        }
        if (StringUtils.isBlank(projectOutline.getSituationOverview())) {
            throw new BaseException("请完善项目大纲情况概述");
        }
        ProjectImprovementList add = MapstructUtils.convert(bo, ProjectImprovementList.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setProjectImprovementId(add.getProjectImprovementId());
        }
        return flag;
    }

    /**
     * 修改项目改善清单
     */
    @Override
    public Boolean updateByBo(ProjectImprovementListBo bo) {
        ProjectImprovementList update = MapstructUtils.convert(bo, ProjectImprovementList.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ProjectImprovementList entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除项目改善清单
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
