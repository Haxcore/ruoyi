package com.supcon.ots.common.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.ots.common.domain.Teacher;
import com.supcon.ots.common.domain.vo.TeacherVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 讲师Mapper接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
@Mapper
public interface TeacherMapper extends BaseMapperPlus<Teacher, TeacherVo> {

    Page<TeacherVo> selectTeacherPageList(Page<Object> build, @Param("teacherName") String teacherName,
                                      @Param("teacherType") String teacherType, @Param("teacherCode") String teacherCode);

    TeacherVo selectTeacherVoById(@Param("teacherId") Long teacherId);

    Long selectCountByTeacherCode(@Param("teacherCode") String teacherCode);

    List<TeacherVo> selectTeacherListByIds(@Param("ids") List<Long> ids);
}
