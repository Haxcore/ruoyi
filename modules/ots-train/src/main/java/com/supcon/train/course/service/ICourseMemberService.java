package com.supcon.train.course.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.course.domain.bo.CourseMemberBo;
import com.supcon.train.course.domain.vo.CourseMemberVo;

import java.util.Collection;

/**
 * 课程成员接口
 *
 * @author lijiaxin
 * @date 2025-02-17
 */
public interface ICourseMemberService {

    /**
     * 批量添加课程成员
     */
    Boolean addCourseMember(CourseMemberBo courseMemberBo);

    /**
     * 批量删除课程成员
     */
    Boolean deleteCourseMemberByIds(Collection<Long> ids);

    /**
     * 查询课程成员
     */
    TableDataInfo<CourseMemberVo> selectCourseMemberList(Long courseId, String name, PageQuery pageQuery);
}
