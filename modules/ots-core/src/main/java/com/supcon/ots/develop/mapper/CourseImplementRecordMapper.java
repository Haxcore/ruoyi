package com.supcon.ots.develop.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.ots.develop.domain.CourseImplementRecord;
import com.supcon.ots.develop.domain.bo.CourseImplementRecordBo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordDetailVo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordVo;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.vo.ImplementProjectInfoVo;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 课程实施记录Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Mapper
public interface CourseImplementRecordMapper extends BaseMapperPlus<CourseImplementRecord, CourseImplementRecordVo> {

    CourseImplementRecordVo selectCourseImplementRecordInfo(@Param("bo") CourseImplementRecordBo bo);

    List<ProjectCoursesVo> selectCourseList(@Param("projectId") Long projectId);

    IPage<CourseImplementRecordDetailVo> selectInfoVoPage(Page<Object> build, Long projectId);

    ImplementProjectInfoVo selectImplementedProjectInfo(@Param("implementRecordId") Long implementRecordId);
}
