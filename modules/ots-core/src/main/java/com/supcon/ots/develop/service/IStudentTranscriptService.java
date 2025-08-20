package com.supcon.ots.develop.service;

import com.supcon.ots.develop.domain.bo.StudentTranscriptBo;
import com.supcon.ots.develop.domain.vo.StudentTranscriptVo;

import java.util.List;

/**
 * 学员成绩单Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
public interface IStudentTranscriptService {

    /**
     * 修改学员成绩单
     *
     * @param bo 学员成绩单
     * @return 是否修改成功
     */
    Boolean updateByBo(StudentTranscriptBo[] bo);

    /**
     * 查询成绩单
     * @param implementRecordId 课程实施记录id
     * @return
     */
    List<StudentTranscriptVo> list(Long implementRecordId);
}
