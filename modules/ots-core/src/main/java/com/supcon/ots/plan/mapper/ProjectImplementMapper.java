package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import com.supcon.ots.plan.domain.ProjectImplement;
import com.supcon.ots.plan.domain.vo.ProjectImplementVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 项目实施Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@Mapper
public interface ProjectImplementMapper extends BaseMapperPlus<ProjectImplement, ProjectImplementVo> {

    /**
     * 查询实施项目
     * @param implMonth
     * @return
     */
    List<ProjectImplementVo> selectTodayCourseList(String implMonth);

    List<ProjectImplementVo> selectCourseListByMonth(String implMonth);

    List<Map<String, Object>> selectChangeInfoList(@Param("implYear") String implYear, @Param("implMonth") String implMonth);

    Map<String, Object> selectChangeBeforeInfo(@Param("projectId") Long projectId, @Param("implDate")String implDate);

    Map<String, Object> selectChangeAfterInfo(@Param("projectId") Long projectId, @Param("implDate")String implDate);

    Map<String, Object> selectProjectImplementVoById(Long projectImplementId);

    List<ProjectCoursesVo> selectProjectCourseList(@Param("projectId") Long projectId);
}
