package com.supcon.train.exam.service;

import java.util.List;

import cn.hutool.json.JSONObject;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.TrainExam;
import com.baomidou.mybatisplus.extension.service.IService;
import com.supcon.train.exam.domain.bo.TrainExamBo;
import com.supcon.train.exam.domain.vo.TrainExamVo;

public interface ITrainExamService extends IService<TrainExam> {

    TableDataInfo<TrainExamVo> queryPageList(TrainExamBo bo,PageQuery pageQuery);
    TrainExamBo add(TrainExamBo bo);
    Boolean update(TrainExamBo bo);
    boolean remove(List<Long> ids);
    boolean addPaper2Exam(long eid, long pid,Long oid);
    public List<TrainExamVo> selectMyExam(TrainExamBo vo);

    TrainExamVo getExamByPrimary(Long eid);

    boolean publish(TrainExamBo bo);

    boolean copy(TrainExamBo bo);

    JSONObject statistic(TrainExamBo bo);

    boolean fixedTimeCheck(TrainExamBo bo);

    boolean checkExamTime(TrainExamBo bo);

    boolean checkExamPaper(TrainExamBo bo);

    Boolean saveReviews(TrainExamBo bo);
}
