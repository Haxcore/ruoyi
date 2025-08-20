package com.supcon.train.exam.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainExam;

import java.util.Date;
import java.util.List;
import com.supcon.train.exam.domain.vo.TrainExamVo;
import org.apache.ibatis.annotations.Mapper;
@Mapper
public interface TrainExamMapper extends BaseMapperPlus<TrainExam, TrainExamVo> {

    List<TrainExamVo> selectExamList(Long userId);
    List<TrainExamVo> selectMyExamList(Long userId, Long deptId, Date publishTime);
    TrainExamVo getExamInfo(Long eid);
}
