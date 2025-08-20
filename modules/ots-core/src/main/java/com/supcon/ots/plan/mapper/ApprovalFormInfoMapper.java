package com.supcon.ots.plan.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.plan.domain.ApprovalFormInfo;
import com.supcon.ots.plan.domain.vo.ApprovalFormInfoVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 审批流程发起Mapper接口
 *
 * @author 张卫东
 * @date 2024-04-11
 */
@Mapper
public interface ApprovalFormInfoMapper extends BaseMapperPlus<ApprovalFormInfo, ApprovalFormInfoVo> {

    void updateFormIdDefaultValue(@Param("tableName") String tableName, @Param("formId") Long formId);
}
