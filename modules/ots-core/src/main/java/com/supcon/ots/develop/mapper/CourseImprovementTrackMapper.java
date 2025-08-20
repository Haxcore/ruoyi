package com.supcon.ots.develop.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.CourseImprovementTrack;
import com.supcon.ots.develop.domain.vo.CourseImprovementTrackVo;
import org.apache.ibatis.annotations.Param;

/**
 * 课程改进跟踪Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-12
 */
public interface CourseImprovementTrackMapper extends BaseMapperPlus<CourseImprovementTrack, CourseImprovementTrackVo> {

    CourseImprovementTrackVo selectInfoById(@Param("improvementTrackId") Long improvementTrackId);

    Page<CourseImprovementTrackVo> selectInfoPage(Page<Object> build, @Param("projectId") Long projectId);
}
