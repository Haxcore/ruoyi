package com.supcon.ots.develop.mapper;

import com.supcon.ots.develop.domain.CourseInspection;
import com.supcon.ots.develop.domain.vo.CourseInspectionVo;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;

/**
 * 课程巡查Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
@Mapper
public interface CourseInspectionMapper extends BaseMapperPlus<CourseInspection, CourseInspectionVo> {

}
