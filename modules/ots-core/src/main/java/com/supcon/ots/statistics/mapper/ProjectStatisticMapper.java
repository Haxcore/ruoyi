package com.supcon.ots.statistics.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticInfoVo;
import com.supcon.ots.statistics.domain.vo.ProjectStatisticVo;
import com.supcon.ots.statistics.domain.vo.StatisticData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProjectStatisticMapper {


    StatisticData selectStatisticData(@Param("year") String year);

    List<String> selectYears();

    IPage<ProjectStatisticVo> selectProjectStatistic(Page<Object> build, @Param("year") String year);

    IPage<ProjectStatisticInfoVo> selectProjectStatisticInfo(Page<Object> build, @Param("projectId") Long projectId);
}
