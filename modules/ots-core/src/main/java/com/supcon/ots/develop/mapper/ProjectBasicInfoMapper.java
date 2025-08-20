package com.supcon.ots.develop.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import com.supcon.ots.develop.domain.bo.ProjectBasicInfoSearchBo;
import com.supcon.ots.develop.domain.bo.ProjectImplementQueryBo;
import com.supcon.ots.develop.domain.vo.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目基础信息Mapper接口
 *
 * @author 张卫东
 * @date 2024-05-23
 */
@Mapper
public interface ProjectBasicInfoMapper extends BaseMapperPlus<ProjectBasicInfo, ProjectBasicInfoVo> {

    IPage<ProjectBasicInfoVo> selectVoPageByCurrentUser(Page<Object> build, @Param("bo") ProjectBasicInfoSearchBo bo, @Param("userId") Long userId,  @Param("isSuperAdmin") String isSuperAdmin);

    ProjectBasicInfoVo selectProjectBasicInfoVoById(Long projectId);

    IPage<ApprovalProjectVo> selectApprovalProjectVoPage(Page<Object> build, @Param("ew") LambdaQueryWrapper<ProjectBasicInfo> lqw);

    ApprovalProjectInfoVo selectApprovalProjectByPjId(Long projectId);

    IPage<ImplementProjectVo> selectImplementProjectVoPage(Page<Object> build, @Param("ew") LambdaQueryWrapper<ProjectBasicInfo> lqw);

    ImplementProjectInfoVo selectImplementProjectInfoVo(@Param("projectId") Long projectId, @Param("bo") ProjectImplementQueryBo bo);

    List<ImplementVarVo> selectImplementVar(@Param("projectId") Long projectId);

    ImplementProjectDetailVo selectImplementProjectInfoVoById(@Param("projectImplementId") Long projectImplementId);

    List<StudentInfoVo> selectStudentsInfo(@Param("userIds") List<Long> userIds);

    IPage<ProjectScheduleInfo> selectProjectSchedule(Page<Object> build, @Param("projectName") String projectName);
}
