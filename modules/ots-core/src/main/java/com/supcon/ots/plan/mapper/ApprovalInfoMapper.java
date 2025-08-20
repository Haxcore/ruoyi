package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.ApprovalInfo;
import com.supcon.ots.plan.domain.vo.ApprovalInfoVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 审批流程发起Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Mapper
public interface ApprovalInfoMapper extends BaseMapperPlus<ApprovalInfo, ApprovalInfoVo> {

}
