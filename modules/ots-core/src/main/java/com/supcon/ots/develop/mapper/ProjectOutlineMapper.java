package com.supcon.ots.develop.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.develop.domain.ProjectOutline;
import com.supcon.ots.develop.domain.vo.ProjectOutlineVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目大纲Mapper接口
 *
 * @author 张卫东
 * @date 2024-06-11
 */
@Mapper
public interface ProjectOutlineMapper extends BaseMapperPlus<ProjectOutline, ProjectOutlineVo> {

}
