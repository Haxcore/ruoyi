package com.supcon.ots.develop.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.CourseImprovementTrack;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import com.supcon.ots.develop.domain.bo.CourseImprovementTrackAddBo;
import com.supcon.ots.develop.domain.bo.CourseImprovementTrackUpdateBo;
import com.supcon.ots.develop.domain.vo.CourseImprovementTrackVo;
import com.supcon.ots.develop.mapper.CourseImprovementTrackMapper;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.supcon.ots.develop.service.ICourseImprovementTrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;

/**
 * 课程改进跟踪Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-10-12
 */
@RequiredArgsConstructor
@Service
public class CourseImprovementTrackServiceImpl implements ICourseImprovementTrackService {

    private final CourseImprovementTrackMapper baseMapper;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    /**
     * 查询课程改进跟踪
     *
     * @param improvementTrackId 主键
     * @return 课程改进跟踪
     */
    @Override
    public CourseImprovementTrackVo queryById(Long improvementTrackId){
        return baseMapper.selectInfoById(improvementTrackId);
    }

    /**
     * 分页查询课程改进跟踪列表
     *
     * @param projectId        查询条件
     * @param pageQuery 分页参数
     * @return 课程改进跟踪分页列表
     */
    @Override
    public TableDataInfo<CourseImprovementTrackVo> queryPageList(Long projectId, PageQuery pageQuery) {
        Page<CourseImprovementTrackVo> result = baseMapper.selectInfoPage(pageQuery.build(), projectId);
        return TableDataInfo.build(result);
    }

    /**
     * 新增课程改进跟踪
     *
     * @param bo 课程改进跟踪
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CourseImprovementTrackAddBo bo) {
        Long projectId = bo.getProjectId();
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectId);

        CourseImprovementTrack courseImprovementTrack = MapstructUtils.convert(bo, CourseImprovementTrack.class);
        courseImprovementTrack.setCourseHour(projectBasicInfo.getSingleClassHour().intValue());
        courseImprovementTrack.setProjectLeader(projectBasicInfo.getProjectLeader());
        courseImprovementTrack.setTeachers(projectBasicInfo.getTeachers());
        return baseMapper.insert(courseImprovementTrack) > 0;
    }

    /**
     * 修改课程改进跟踪
     *
     * @param bo 课程改进跟踪
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CourseImprovementTrackUpdateBo bo) {
        CourseImprovementTrack update = MapstructUtils.convert(bo, CourseImprovementTrack.class);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 校验并批量删除课程改进跟踪信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
