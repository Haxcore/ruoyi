package com.supcon.ots.develop.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.ots.develop.constants.ProjectBasicInfoStatus;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import com.supcon.ots.develop.domain.bo.ProjectBasicInfoSearchBo;
import com.supcon.ots.develop.domain.bo.ProjectDemandModifyBo;
import com.supcon.ots.develop.domain.vo.ProjectBasicInfoVo;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.supcon.ots.develop.service.IProjectBasicInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 项目基础信息Service业务层处理
 *
 * @author 张卫东
 * @date 2024-05-23
 */
@RequiredArgsConstructor
@Service
public class ProjectBasicInfoServiceImpl implements IProjectBasicInfoService {

    private final ProjectBasicInfoMapper baseMapper;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    /**
     * 查询项目基础信息
     */
    @Override
    public ProjectBasicInfoVo queryById(Long projectId){
        return baseMapper.selectProjectBasicInfoVoById(projectId);
    }

    /**
     * 查询项目基础信息列表
     */
    @Override
    public TableDataInfo<ProjectBasicInfoVo> queryPageList(ProjectBasicInfoSearchBo bo, PageQuery pageQuery) {
        String isSuperAdmin = LoginHelper.isSuperAdmin() ? "1" : "0";
        IPage<ProjectBasicInfoVo> result = baseMapper.selectVoPageByCurrentUser(pageQuery.build(), bo, LoginHelper.getUserId(), isSuperAdmin);
        return TableDataInfo.build(result);
    }

    @Override
    public Boolean modifyProjectDemand(ProjectDemandModifyBo bo) {
        ProjectBasicInfo update = MapstructUtils.convert(bo, ProjectBasicInfo.class);
        //修改项目状态为开发中
        Long projectId = bo.getProjectId();
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectId);
        if (ProjectBasicInfoStatus.TO_BE_DEVELOPED.equals(projectBasicInfo.getStatus())) {
            update.setStatus(ProjectBasicInfoStatus.OUTLINE_DEVELOPING);
        }
        return baseMapper.updateById(update) > 0;
    }

}
