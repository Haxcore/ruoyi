package com.supcon.ots.statistics.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticInfoVo;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticVo;
import com.supcon.ots.statistics.domain.vo.StatisticData;

import java.util.List;

public interface IProjectStatisticService {

    StatisticData getStatisticData(String year);

    List<String> getYears();

    TableDataInfo<ProjectStatisticVo> getProjectStatistic(PageQuery pageQuery, String year);

    TableDataInfo<ProjectStatisticInfoVo> getProjectStatisticInfo(Long id, PageQuery pageQuery);
}
