package com.supcon.ots.statistics.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerInfoVo;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerVo;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface LearnerLedgerMapper {

    IPage<LearnerLedgerVo> selectLearnerLedgerList(Page<Object> build, @Param("name") String name);

    @MapKey("learnerId")
    Map<Long, Map<Long, BigDecimal>> selectLearnerAllLearnTime(@Param("learnerIds") List<Long> learnerIds);

    IPage<LearnerLedgerInfoVo> selectLearnerLedgerInfo(Page<Object> build, @Param("learnerId") Long learnerId);
}
