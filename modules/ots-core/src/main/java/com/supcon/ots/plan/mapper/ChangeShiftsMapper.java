package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.ChangeShifts;
import com.supcon.ots.plan.domain.vo.ChangeShiftsVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 倒班信息基础Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-12
 */
@Mapper
public interface ChangeShiftsMapper extends BaseMapperPlus<ChangeShifts, ChangeShiftsVo> {

}
