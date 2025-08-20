package com.supcon.ots.develop.service.impl;

import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.ots.develop.domain.ProjectAssessmentReport;
import com.supcon.ots.develop.domain.TeacherAssessmentReport;
import com.supcon.ots.develop.domain.bo.ProjectAssessmentReportBo;
import com.supcon.ots.develop.domain.vo.ProjectAssessmentReportVo;
import com.supcon.ots.develop.mapper.ProjectAssessmentReportMapper;
import com.supcon.ots.develop.mapper.TeacherAssessmentReportMapper;
import com.supcon.ots.develop.service.IProjectAssessmentReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 项目评估报告Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@RequiredArgsConstructor
@Service
public class ProjectAssessmentReportServiceImpl implements IProjectAssessmentReportService {

    private final ProjectAssessmentReportMapper baseMapper;

    private final TeacherAssessmentReportMapper teacherAssessmentReportMapper;

    /**
     * 根据项目id查询项目评估报告
     *
     * @param projectId 项目id
     * @return
     */
    @Override
    public ProjectAssessmentReportVo queryByProjectId(Long projectId) {
        return baseMapper.selectVoByProjectId(projectId);
    }

    /**
     * 保存项目评估报告
     *
     * @param bo
     * @return
     */
    @Override
    public Boolean saveByBo(ProjectAssessmentReportBo bo) {
        Long projectAssessmentReportId = bo.getProjectAssessmentReportId();
        ProjectAssessmentReport projectAssessmentReport = MapstructUtils.convert(bo, ProjectAssessmentReport.class);
        List<TeacherAssessmentReport> teacherAssessmentReports = bo.getTeacherAssessmentReports().stream().map(e -> MapstructUtils.convert(e, TeacherAssessmentReport.class)).toList();
        //新增
        if (Objects.isNull(projectAssessmentReportId) && teacherAssessmentReports.stream().allMatch(o -> Objects.isNull(o.getTeacherAssessmentReportId()))) {
            baseMapper.insert(projectAssessmentReport);
            teacherAssessmentReports.forEach(e -> {
                e.setProjectAssessmentReportId(projectAssessmentReport.getProjectAssessmentReportId());
                e.setProjectId(projectAssessmentReport.getProjectId());
            });
            return teacherAssessmentReportMapper.insertBatch(teacherAssessmentReports);
        } else {//修改
            teacherAssessmentReports.forEach(e -> e.setTeacherId(null));
            return baseMapper.updateById(projectAssessmentReport) > 0 && teacherAssessmentReportMapper.updateBatchById(teacherAssessmentReports);
        }
    }
}
