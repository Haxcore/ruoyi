package com.supcon.ots.develop.mapper;

import com.supcon.ots.develop.domain.StudentTranscript;
import com.supcon.ots.develop.domain.vo.StudentTranscriptVo;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学员成绩单Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Mapper
public interface StudentTranscriptMapper extends BaseMapperPlus<StudentTranscript, StudentTranscriptVo> {

    List<StudentTranscriptVo> selectListByImplementRecordId(@Param("implementRecordId") Long implementRecordId);
}
