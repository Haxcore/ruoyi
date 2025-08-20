package com.supcon.ots.plan.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.supcon.common.core.exception.ServiceException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.SpringUtils;
import com.supcon.common.excel.core.ExcelListener;
import com.supcon.common.excel.core.ExcelResult;
import com.supcon.ots.plan.domain.ProjectInfo;
import com.supcon.ots.plan.domain.vo.ProjectInfoVo;
import com.supcon.ots.plan.mapper.ProjectInfoMapper;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 年度计划信息自定义导入
 *
 * @author 张卫东
 */
@Slf4j
public class ProjectInfoImportListener extends AnalysisEventListener<ProjectInfoVo> implements ExcelListener<ProjectInfoVo> {

    private final ProjectInfoMapper projectInfoMapper;

    private final Long yearlyPlanId;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        super.onException(exception, context);
    }

    public ProjectInfoImportListener(Long yearlyPlanId) {
        this.projectInfoMapper = SpringUtils.getBean(ProjectInfoMapper.class);
        this.yearlyPlanId = yearlyPlanId;
    }

    @Override
    public void invoke(ProjectInfoVo projectInfoVo, AnalysisContext context) {
        try {
            ProjectInfo projectInfo = MapstructUtils.convert(projectInfoVo, ProjectInfo.class);
            projectInfo.setYearlyPlanId(this.yearlyPlanId);
            if (projectInfoMapper.insert(projectInfo) > 0) {
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、项目： ").append(projectInfoVo.getProjectName()).append(" 导入成功");
            } else {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、项目： ").append(projectInfoVo.getProjectName()).append(" 导入失败");
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、项目 " + projectInfoVo.getProjectName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<ProjectInfoVo> getExcelResult() {
        return new ExcelResult<>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<ProjectInfoVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }
}
