package com.supcon.ots.plan.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.ImplementChange;
import com.supcon.ots.plan.domain.bo.ProjectImplementChangeSearchBo;
import com.supcon.ots.plan.domain.vo.ImplementChangeVo;
import com.supcon.ots.plan.domain.vo.ProjectChangeVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ImplementChangeMapper extends BaseMapperPlus<ImplementChange, ImplementChangeVo> {

    Page<ProjectChangeVo> selectPageList(Page<Object> build, @Param("bo") ProjectImplementChangeSearchBo bo);
}
