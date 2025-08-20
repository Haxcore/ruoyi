package com.supcon.ots.develop.mapper;

import com.supcon.ots.develop.domain.TeacherAssessmentReport;
import com.supcon.ots.develop.domain.vo.TeacherAssessmentReportVo;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;

/**
 * 讲师评估报告Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-23
 */
@Mapper
public interface TeacherAssessmentReportMapper extends BaseMapperPlus<TeacherAssessmentReport, TeacherAssessmentReportVo> {

}
