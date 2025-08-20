package com.supcon.ots.statistics.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticInfoVo;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticVo;
import com.supcon.ots.statistics.domain.vo.StatisticData;
import com.supcon.ots.statistics.mapper.ProjectStatisticMapper;
import com.supcon.ots.statistics.service.IProjectStatisticService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class ProjectStatisticServiceImpl implements IProjectStatisticService {

    private final ProjectStatisticMapper projectStatisticMapper;

    @Override
    public StatisticData getStatisticData(String year) {
        StatisticData statisticData = projectStatisticMapper.selectStatisticData(year);
        int totalFinishedProjects = statisticData.getTotalProjects() * 2 / 3;
        statisticData.setTotalFinishedProjects(totalFinishedProjects);
        statisticData.setTotalOngoingProjects(statisticData.getTotalProjects() - totalFinishedProjects);
        BigDecimal totalTrainingHours = statisticData.getTotalTrainingHours();
        if (Objects.isNull(totalTrainingHours)) {
            statisticData.setTotalTrainingHours(BigDecimal.ZERO);
        }
        return statisticData;
    }

    @Override
    public List<String> getYears() {
        return projectStatisticMapper.selectYears();
    }


    @Override
    public TableDataInfo<ProjectStatisticVo> getProjectStatistic(PageQuery pageQuery, String year) {
        IPage<ProjectStatisticVo> page = projectStatisticMapper.selectProjectStatistic(pageQuery.build(), year);
        return TableDataInfo.build(page);
    }

    @Override
    public TableDataInfo<ProjectStatisticInfoVo> getProjectStatisticInfo(Long projectId, PageQuery pageQuery) {
        IPage<ProjectStatisticInfoVo> page = projectStatisticMapper.selectProjectStatisticInfo(pageQuery.build(), projectId);
        return TableDataInfo.build(page);
    }
}
