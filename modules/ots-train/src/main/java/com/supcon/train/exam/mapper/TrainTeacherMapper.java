package com.supcon.train.exam.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainTeacher;
import com.supcon.train.exam.domain.vo.TrainTeacherVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TrainTeacherMapper extends BaseMapperPlus<TrainTeacher, TrainTeacherVo> {

    List<TrainTeacherVo> selectTeacherList(Long examId);
}
