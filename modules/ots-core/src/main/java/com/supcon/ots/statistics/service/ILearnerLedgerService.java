package com.supcon.ots.statistics.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerInfoVo;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerVo;

public interface ILearnerLedgerService {

    /**
     * 获取学员台账列表
     * @param name 姓名
     * @param pageQuery 分页查询
     * @return
     */
    TableDataInfo<LearnerLedgerVo> getLearnerLedgerForm(String name, PageQuery pageQuery);

    /**
     * 获取学员台账详情
     * @param learnerId 学员id
     * @param pageQuery 分页参数
     * @return
     */
    TableDataInfo<LearnerLedgerInfoVo> getLearnerLedgerDetailsById(Long learnerId, PageQuery pageQuery);
}
