package com.supcon.train.course.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.course.domain.CourseMember;
import com.supcon.train.course.domain.vo.CourseMemberVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 课程成员Mapper接口
 *
 * @author lijiaxin
 * @date 2025-02-17
 */
@Mapper
public interface CourseMemberMapper extends BaseMapperPlus<CourseMember, CourseMemberVo> {

    int addCourseMember(CourseMember courseMember);

    Page<CourseMemberVo> selectCourseMemberList(Page<Object> build, Long courseId, String name);

    List<Long> selectUserIdList(Long courseId);

    List<CourseMemberVo> selectMemberListByCourseId(Long courseId);
}
