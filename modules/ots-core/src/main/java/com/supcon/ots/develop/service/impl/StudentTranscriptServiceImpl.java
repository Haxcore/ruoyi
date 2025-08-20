package com.supcon.ots.develop.service.impl;

import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.ots.develop.domain.StudentTranscript;
import com.supcon.ots.develop.domain.bo.StudentTranscriptBo;
import com.supcon.ots.develop.domain.vo.StudentTranscriptVo;
import com.supcon.ots.develop.mapper.StudentTranscriptMapper;
import com.supcon.ots.develop.service.IStudentTranscriptService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * 学员成绩单Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@RequiredArgsConstructor
@Service
public class StudentTranscriptServiceImpl implements IStudentTranscriptService {

    private final StudentTranscriptMapper baseMapper;

    /**
     * 修改学员成绩单
     *
     * @param bos 学员成绩单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(StudentTranscriptBo[] bos) {
        List<StudentTranscript> studentTranscripts = Arrays.stream(bos).map(bo -> MapstructUtils.convert(bo, StudentTranscript.class)).toList();
        return baseMapper.updateBatchById(studentTranscripts);
    }

    /**
     * 查询成绩单
     *
     * @param implementRecordId 课程实施记录id
     * @return
     */
    @Override
    public List<StudentTranscriptVo> list(Long implementRecordId) {
        return baseMapper.selectListByImplementRecordId(implementRecordId);
    }

}
