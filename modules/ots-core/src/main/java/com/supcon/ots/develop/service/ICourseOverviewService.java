package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.CourseOverviewBo;
import com.supcon.ots.develop.domain.vo.CourseOverviewVo;

import java.util.Collection;
import java.util.List;

/**
 * 项目大纲详情Service接口
 *
 * @author 张卫东
 * @date 2024-06-11
 */
public interface ICourseOverviewService {

    /**
     * 查询项目大纲详情
     */
    CourseOverviewVo queryById(Long courseId);

    /**
     * 查询项目大纲详情列表
     */
    TableDataInfo<CourseOverviewVo> queryPageList(Long projectId, PageQuery pageQuery);

    /**
     * 查询项目大纲详情列表
     */
    List<CourseOverviewVo> queryList(CourseOverviewBo bo);

    /**
     * 新增项目大纲详情
     */
    Boolean insertByBo(CourseOverviewBo bo);

    /**
     * 修改项目大纲详情
     */
    Boolean updateByBo(CourseOverviewBo bo);

    /**
     * 校验并批量删除项目大纲详情信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
