package com.supcon.ots.archive.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.archive.domain.ProjectArchiveMaterial;
import com.supcon.ots.archive.domain.vo.ImplementRecordVo;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialInfoVo;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目归档资料Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@Mapper
public interface ProjectArchiveMaterialMapper extends BaseMapperPlus<ProjectArchiveMaterial, ProjectArchiveMaterialInfoVo> {


    Page<ProjectArchiveMaterialVo> selectInfoVoPage(Page<Object> build, @Param("materialName") String materialName, @Param("archiveTime") String archiveTime);

    List<ImplementRecordVo> selectCourseImplementList(@Param("projectId") Long projectId);
}
