package com.supcon.ots.develop.mapper;

import com.supcon.ots.develop.domain.AnswerRecord;
import com.supcon.ots.develop.domain.vo.AnswerRecordVo;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 问卷记录Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-09-21
 */
@Mapper
public interface AnswerRecordMapper extends BaseMapperPlus<AnswerRecord, AnswerRecordVo> {

    List<AnswerRecordVo> selectListByProjectId(@Param("projectId") Long projectId);
}
