package com.supcon.ots.plan.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.DeptEntry;
import com.supcon.ots.plan.domain.bo.DeptEntrySearchBo;
import com.supcon.ots.plan.domain.vo.DeptEntryVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 部门报名表Mapper接口
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Mapper
public interface DeptEntryMapper extends BaseMapperPlus<DeptEntry, DeptEntryVo> {

    Page<DeptEntryVo> selectEntryList(Page<Object> build, @Param("bo") DeptEntrySearchBo bo, @Param("deptId") Long deptId);

    Map<String, Object> selectEntryById(@Param("entryId") Long entryId);

    List<Map<String, Object> >selectUserList(@Param("userIds") String userIds);

    Page<Map<String, Object>> edccGetEntryList(Page<Object> build, @Param("implDate") String implDate, @Param("bo") DeptEntrySearchBo bo);

    List<Map<String, Object>> edccGetEntryListByImplId(@Param("projectImplId") Long projectImplId);

    List<Long> selectUserByDeptAndRole(@Param("deptId") Long deptId, @Param("roleId") Long roleId);
}
