package com.supcon.ots.plan.mapper;


import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.ApprovalNodeConfig;
import com.supcon.ots.plan.domain.vo.ApprovalNodeConfigVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 审批流程节点规则配置Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Mapper
public interface ApprovalNodeConfigMapper extends BaseMapperPlus<ApprovalNodeConfig, ApprovalNodeConfigVo> {

}
