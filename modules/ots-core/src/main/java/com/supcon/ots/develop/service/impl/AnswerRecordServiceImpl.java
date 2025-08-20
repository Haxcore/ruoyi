package com.supcon.ots.develop.service.impl;

import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.ots.develop.domain.AnswerRecord;
import com.supcon.ots.develop.domain.bo.AnswerRecordAddBo;
import com.supcon.ots.develop.mapper.AnswerRecordMapper;
import com.supcon.ots.develop.service.IAnswerRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 问卷记录Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-09-21
 */
@RequiredArgsConstructor
@Service
public class AnswerRecordServiceImpl implements IAnswerRecordService {

    private final AnswerRecordMapper baseMapper;

    /**
     * 新增问卷记录
     *
     * @param bos 问卷记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(List<AnswerRecordAddBo> bos) {
        List<AnswerRecord> answerRecords = bos.stream().map(bo -> MapstructUtils.convert(bo, AnswerRecord.class)).toList();
        return baseMapper.insertBatch(answerRecords);
    }
}
