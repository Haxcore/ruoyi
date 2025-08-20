package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.ApprovalRecord;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 审批记录Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Mapper
public interface ApprovalRecordMapper extends BaseMapperPlus<ApprovalRecord, ApprovalRecordVo> {

}
