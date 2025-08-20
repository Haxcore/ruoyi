package com.supcon.ots.develop.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.ProjectFocus;
import com.supcon.ots.develop.domain.vo.ProjectFocusVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目重点说明Mapper接口
 *
 * @author 张卫东
 * @date 2024-06-08
 */
@Mapper
public interface ProjectFocusMapper extends BaseMapperPlus<ProjectFocus, ProjectFocusVo> {

}
