package com.supcon.ots.develop.mapper;

import com.supcon.ots.develop.domain.ProjectAssessmentReport;
import com.supcon.ots.develop.domain.vo.ProjectAssessmentReportVo;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 项目评估报告Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Mapper
public interface ProjectAssessmentReportMapper extends BaseMapperPlus<ProjectAssessmentReport, ProjectAssessmentReportVo> {

    ProjectAssessmentReportVo selectVoByProjectId(@Param("projectId") Long projectId);
}
