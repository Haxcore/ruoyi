package com.supcon.ots.develop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.CourseOverview;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import com.supcon.ots.develop.domain.ProjectOutline;
import com.supcon.ots.develop.domain.bo.CourseOverviewBo;
import com.supcon.ots.develop.domain.vo.CourseOverviewVo;
import com.supcon.ots.develop.mapper.CourseOverviewMapper;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.supcon.ots.develop.mapper.ProjectOutlineMapper;
import com.supcon.ots.develop.service.ICourseOverviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 课程概述详情Service业务层处理
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@RequiredArgsConstructor
@Service
public class CourseOverviewServiceImpl implements ICourseOverviewService {

    private final CourseOverviewMapper baseMapper;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    private final ProjectOutlineMapper projectOutlineMapper;

    /**
     * 查询课程概述详情
     */
    @Override
    public CourseOverviewVo queryById(Long courseId) {
        return baseMapper.selectDetailVoById(courseId);
    }

    /**
     * 查询课程概述详情列表
     */
    @Override
    public TableDataInfo<CourseOverviewVo> queryPageList(Long projectId, PageQuery pageQuery) {
        Page<CourseOverviewVo> result = baseMapper.selectDetailVoPage(pageQuery.build(), projectId);
        return TableDataInfo.build(result);
    }

    /**
     * 查询课程概述详情列表
     */
    @Override
    public List<CourseOverviewVo> queryList(CourseOverviewBo bo) {
        LambdaQueryWrapper<CourseOverview> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CourseOverview> buildQueryWrapper(CourseOverviewBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CourseOverview> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getProjectOutlineId() != null, CourseOverview::getProjectOutlineId, bo.getProjectOutlineId());
        lqw.like(StringUtils.isNotBlank(bo.getCourseName()), CourseOverview::getCourseName, bo.getCourseName());
        lqw.eq(bo.getProjectId() != null, CourseOverview::getProjectId, bo.getProjectId());
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), CourseOverview::getProjectName, bo.getProjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getTeachers()), CourseOverview::getTeachers, bo.getTeachers());
        return lqw;
    }

    /**
     * 新增课程概述详情
     */
    @Override
    public Boolean insertByBo(CourseOverviewBo bo) {
        Long projectOutlineId = bo.getProjectOutlineId();
        ProjectOutline projectOutline = projectOutlineMapper.selectById(projectOutlineId);
        if (StringUtils.isBlank(projectOutline.getProjectDemandType())) {
            throw new BaseException("请完善课程概述需求方式");
        }
        if (StringUtils.isBlank(projectOutline.getSituationOverview())) {
            throw new BaseException("请完善课程概述情况概述");
        }

        Long projectId = bo.getProjectId();
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectId);
        Long teachNumber = projectBasicInfo.getTeachNumber();

        Long count = baseMapper.selectCount(Wrappers.<CourseOverview>lambdaQuery().eq(CourseOverview::getProjectOutlineId, projectOutlineId));
        if (count >= teachNumber) {
            throw new BaseException("课程数量大于授课次数");
        }

        Long singleClassHour = projectBasicInfo.getSingleClassHour();
        CourseOverview add = MapstructUtils.convert(bo, CourseOverview.class);
        add.setClassHour(singleClassHour.intValue());
        return baseMapper.insert(add) > 0;
    }

    /**
     * 修改课程概述详情
     */
    @Override
    public Boolean updateByBo(CourseOverviewBo bo) {
        CourseOverview update = MapstructUtils.convert(bo, CourseOverview.class);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 批量删除课程概述详情
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
