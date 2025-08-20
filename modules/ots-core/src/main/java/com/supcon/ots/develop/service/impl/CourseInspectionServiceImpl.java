package com.supcon.ots.develop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.constants.InspectionStatus;
import com.supcon.ots.develop.domain.CourseInspection;
import com.supcon.ots.develop.domain.bo.CourseInspectionModifyBo;
import com.supcon.ots.develop.domain.bo.CourseInspectionSearchBo;
import com.supcon.ots.develop.domain.vo.CourseInspectionVo;
import com.supcon.ots.develop.mapper.CourseInspectionMapper;
import com.supcon.ots.develop.service.ICourseInspectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 课程巡查Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
@RequiredArgsConstructor
@Service
public class CourseInspectionServiceImpl implements ICourseInspectionService {

    private final CourseInspectionMapper baseMapper;

    /**
     * 查询课程巡查
     *
     * @param courseInspectionId 主键
     * @return 课程巡查
     */
    @Override
    public CourseInspectionVo queryById(Long courseInspectionId){
        return baseMapper.selectVoById(courseInspectionId);
    }

    /**
     * 分页查询课程巡查列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课程巡查分页列表
     */
    @Override
    public TableDataInfo<CourseInspectionVo> queryPageList(CourseInspectionSearchBo bo, PageQuery pageQuery) {
        Date beginImplDate = bo.getBeginImplDate();
        Date endImplDate = bo.getEndImplDate();
        String inspectionStatus = bo.getInspectionStatus();

        LambdaQueryWrapper<CourseInspection> lqw = Wrappers.<CourseInspection>lambdaQuery()
            .between(beginImplDate != null && endImplDate != null, CourseInspection::getImplDate, beginImplDate, endImplDate)
            .eq(StringUtils.isNotBlank(inspectionStatus), CourseInspection::getInspectionStatus, inspectionStatus);
        Page<CourseInspectionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 修改课程巡查
     *
     * @param bo 课程巡查
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CourseInspectionModifyBo bo) {
        CourseInspection update = MapstructUtils.convert(bo, CourseInspection.class);
        CourseInspectionVo courseInspectionVo = baseMapper.selectVoById(bo.getCourseInspectionId());
        if (InspectionStatus.INSPECTION.equals(courseInspectionVo.getInspectionStatus())) {
            throw new BaseException("课程已巡查，无法修改巡查内容");
        }
        update.setInspectionStatus(InspectionStatus.INSPECTION);
        return baseMapper.updateById(update) > 0;
    }
}
