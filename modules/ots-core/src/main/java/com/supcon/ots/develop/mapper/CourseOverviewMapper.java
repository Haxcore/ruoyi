package com.supcon.ots.develop.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.CourseOverview;
import com.supcon.ots.develop.domain.vo.CourseOverviewVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 项目大纲详情Mapper接口
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Mapper
public interface CourseOverviewMapper extends BaseMapperPlus<CourseOverview, CourseOverviewVo> {

    CourseOverviewVo selectDetailVoById(Long courseId);

    Page<CourseOverviewVo> selectDetailVoPage(Page<Object> build, @Param("projectId") Long projectId);
}
