package com.supcon.ots.plan.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.ProjectInfo;
import com.supcon.ots.plan.domain.vo.ProjectInfoExportVo;
import com.supcon.ots.plan.domain.vo.ProjectInfoVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 项目信息Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-07
 */
@Mapper
public interface ProjectInfoMapper extends BaseMapperPlus<ProjectInfo, ProjectInfoVo> {
    IPage<ProjectInfoVo> selectProjectInfoVoPage(IPage<ProjectInfoVo> page, @Param("ew") LambdaQueryWrapper<ProjectInfo> lqw);
    List<ProjectInfoExportVo> selectExcelList(@Param("yearlyPlanId") Long yearlyPlanId);

    List<ProjectInfoVo> selectPlanImplList(@Param("yearlyPlanId") Long yearlyPlanId);

    ProjectInfoVo selectProjectInfoVoById(@Param("projectId")Long projectId);

    IPage<Map<String, Object>> selectImplProjectPage(IPage<Map<String, Object>> build, @Param("ew") QueryWrapper<ProjectInfo> lqw);

    Map<String, Object> selectInfoById(@Param("projectId") Long projectId, @Param("implDate")Date implDate);
}
