package com.supcon.train.exam.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainExamError;
import com.supcon.train.exam.domain.vo.TrainExamErrorVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TrainExamErrorMapper extends BaseMapperPlus<TrainExamError, TrainExamErrorVo> {

    Page<TrainExamErrorVo> getExamErrorList(Page<Object> build,@Param("eid") Long eid,@Param("uname") String name , @Param("errorRelease") Boolean release);
}
