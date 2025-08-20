package com.supcon.ots.develop.service;

import com.supcon.ots.develop.domain.bo.ProjectAssessmentReportBo;
import com.supcon.ots.develop.domain.vo.ProjectAssessmentReportVo;

/**
 * 项目评估报告Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
public interface IProjectAssessmentReportService {

    /**
     * 根据项目id查询项目评估报告
     * @param projectId 项目id
     * @return
     */
    ProjectAssessmentReportVo queryByProjectId(Long projectId);

    /**
     * 保存项目评估报告
     * @param bo
     * @return
     */
    Boolean saveByBo(ProjectAssessmentReportBo bo);
}
