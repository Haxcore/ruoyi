package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.CourseImprovementTrackAddBo;
import com.supcon.ots.develop.domain.bo.CourseImprovementTrackUpdateBo;
import com.supcon.ots.develop.domain.vo.CourseImprovementTrackVo;

import java.util.Collection;

/**
 * 课程改进跟踪Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-12
 */
public interface ICourseImprovementTrackService {

    /**
     * 查询课程改进跟踪
     *
     * @param improvementTrackId 主键
     * @return 课程改进跟踪
     */
    CourseImprovementTrackVo queryById(Long improvementTrackId);

    /**
     * 分页查询课程改进跟踪列表
     *
     * @param projectId 项目id
     * @param pageQuery 分页参数
     * @return 课程改进跟踪分页列表
     */
    TableDataInfo<CourseImprovementTrackVo> queryPageList(Long projectId, PageQuery pageQuery);

    /**
     * 新增课程改进跟踪
     *
     * @param bo 课程改进跟踪
     * @return 是否新增成功
     */
    Boolean insertByBo(CourseImprovementTrackAddBo bo);

    /**
     * 修改课程改进跟踪
     *
     * @param bo 课程改进跟踪
     * @return 是否修改成功
     */
    Boolean updateByBo(CourseImprovementTrackUpdateBo bo);

    /**
     * 校验并批量删除课程改进跟踪信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
