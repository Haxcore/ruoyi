package com.supcon.train.exam.service;

import com.supcon.common.core.domain.R;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.bo.TrainPaperBo;
import com.supcon.train.exam.domain.bo.TrainPaperQuestionBo;
import com.supcon.train.exam.domain.vo.TrainPaperVo;
import java.util.List;

public interface IPaperService{

    TableDataInfo<TrainPaperVo> queryPageList(TrainPaperBo bo, PageQuery pageQuery);

    Long add(TrainPaperBo bo);

    boolean remove(List<Long> list);

    R<Boolean> savePaperSetting(TrainPaperBo bo);

    boolean addQuestion2Paper(TrainPaperQuestionBo bo);

    TrainPaperVo getPaperById(long id);

    TrainPaperVo generatePractice(Long pId);

    TrainPaperVo generatePaper(Long qId, Long examId);

    boolean removeQuestionToPaper(TrainPaperQuestionBo bo);

    boolean existPaper(Long pid);
}
