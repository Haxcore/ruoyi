package com.supcon.train.exam.service;

import com.supcon.common.core.domain.R;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.bo.TrainExamReportBo;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;

public interface ITrainExamReportService{

    Long submit(TrainExamReportBo bo);

    TableDataInfo<TrainExamReportVo> list(TrainExamReportBo bo, PageQuery pageQuery);

    R<TrainExamReportVo> getInfo(Long eid);

    R<String> review(TrainExamReportBo bo);

    void saveTempAnswer(TrainExamReportBo bo);

    TableDataInfo<TrainExamReportVo> rank(TrainExamReportBo bo, PageQuery pageQuery);
}
