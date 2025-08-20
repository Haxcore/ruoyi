package com.supcon.ots.develop.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.ProjectImprovementList;
import com.supcon.ots.develop.domain.vo.ProjectImprovementListVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目改善清单Mapper接口
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Mapper
public interface ProjectImprovementListMapper extends BaseMapperPlus<ProjectImprovementList, ProjectImprovementListVo> {

}
