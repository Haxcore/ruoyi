package com.supcon.ots.develop.service;

import com.supcon.ots.develop.domain.bo.AnswerRecordAddBo;

import java.util.List;

/**
 * 问卷记录Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-09-21
 */
public interface IAnswerRecordService {

    /**
     * 新增问卷记录
     *
     * @param bos 问卷记录
     * @return 是否新增成功
     */
    Boolean insertByBo(List<AnswerRecordAddBo> bos);
}
