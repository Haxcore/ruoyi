package com.supcon.train.exam.mapper;

import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainPaperSetting;
import com.supcon.train.exam.domain.vo.TrainPaperSettingVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TrainPaperSettingNodeMapper extends BaseMapperPlus<TrainPaperSetting, TrainPaperSettingVo> {

}
