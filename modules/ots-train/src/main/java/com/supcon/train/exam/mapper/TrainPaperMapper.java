package com.supcon.train.exam.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainPaper;
import com.supcon.train.exam.domain.vo.TrainPaperVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface TrainPaperMapper extends BaseMapperPlus<TrainPaper, TrainPaperVo> {

    @Select("SELECT qb.* " +
        "FROM ots_train_exam_paper tpq " +
        "JOIN ots_train_paper qb ON tpq.paper_id = qb.id " +
        "WHERE tpq.exam_id = #{eid}")
    TrainPaperVo selectPaperByExam(@Param("eid") Long eid);

    TrainPaperVo getPaperInfo(long id);
}
