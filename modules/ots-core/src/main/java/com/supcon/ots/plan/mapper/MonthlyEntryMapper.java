package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.MonthlyEntry;
import com.supcon.ots.plan.domain.vo.MonthlyEntryVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 月度报名Mapper接口
 *
 * @author 张卫东
 * @date 2024-05-16
 */
@Mapper
public interface MonthlyEntryMapper extends BaseMapperPlus<MonthlyEntry, MonthlyEntryVo> {

}
