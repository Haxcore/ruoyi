package com.supcon.ots.statistics.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerInfoVo;
import com.supcon.ots.statistics.domain.vo.LearnerLedgerVo;
import com.supcon.ots.statistics.mapper.LearnerLedgerMapper;
import com.supcon.ots.statistics.service.ILearnerLedgerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class LearnerLedgerServiceImpl implements ILearnerLedgerService {

    private final LearnerLedgerMapper learnerLedgerMapper;

    /**
     * 获取学员台账列表
     *
     * @param name      姓名
     * @param pageQuery 分页查询
     * @return
     */
    @Override
    public TableDataInfo<LearnerLedgerVo> getLearnerLedgerForm(String name, PageQuery pageQuery) {
        IPage<LearnerLedgerVo> page = learnerLedgerMapper.selectLearnerLedgerList(pageQuery.build(), name);
        List<Long> learnerIds = page.getRecords().stream().map(LearnerLedgerVo::getLearnerId).toList();
        if (CollUtil.isNotEmpty(learnerIds)) {
            Map<Long, Map<Long, BigDecimal>> map =  learnerLedgerMapper.selectLearnerAllLearnTime(learnerIds);
            page.getRecords().stream().forEach(e -> e.setAllLearnTime(map.get(e.getLearnerId()).get("allLearnTime")));
        }
        return TableDataInfo.build(page);
    }

    /**
     * 获取学员台账详情
     *
     * @param learnerId    工号
     * @param pageQuery 分页参数
     * @return
     */
    @Override
    public TableDataInfo<LearnerLedgerInfoVo> getLearnerLedgerDetailsById(Long learnerId, PageQuery pageQuery) {
        IPage<LearnerLedgerInfoVo> page = learnerLedgerMapper.selectLearnerLedgerInfo(pageQuery.build(), learnerId);
        return TableDataInfo.build(page);
    }
}
