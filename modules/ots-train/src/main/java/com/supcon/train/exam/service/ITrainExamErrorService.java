package com.supcon.train.exam.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.TrainExamError;
import com.supcon.train.exam.domain.bo.TrainExamErrorBo;
import com.supcon.train.exam.domain.vo.TrainExamErrorVo;

public interface ITrainExamErrorService extends IService<TrainExamError> {
    TableDataInfo<TrainExamErrorVo> list(TrainExamErrorBo bo, PageQuery pageQuery);

    boolean add(TrainExamErrorBo bo);

    boolean release(TrainExamErrorBo bo);
}
