package com.supcon.train.course.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.system.domain.vo.SysDeptVo;
import com.supcon.system.domain.vo.SysUserVo;
import com.supcon.system.mapper.SysDeptMapper;
import com.supcon.system.mapper.SysUserMapper;
import com.supcon.train.course.domain.CourseMember;
import com.supcon.train.course.domain.bo.CourseMemberBo;
import com.supcon.train.course.domain.vo.CourseMemberVo;
import com.supcon.train.course.mapper.CourseMemberMapper;
import com.supcon.train.course.service.ICourseMemberService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * 课程成员Service业务逻辑层处理
 *
 * @author lijiaxin
 * @date 2025-02-17
 */
@RequiredArgsConstructor
@Service
public class CourseMemberServiceImpl implements ICourseMemberService {

    private final CourseMemberMapper courseMemberMapper;
    private final SysUserMapper sysUserMapper;
    private final SysDeptMapper sysDeptMapper;
    private final Random random = new Random();

    /**
     * 添加课程成员
     * @param courseMemberList 课程成员集合
     * @param courseId 课程id
     * @param userId 人员id
     * @param deptName 部门名称
     */
    public void addCourseMember(List<CourseMember> courseMemberList, Long courseId, Long userId, String deptName) {
        CourseMember courseMember = new CourseMember();
        long uniqueSuffix = random.nextInt(1000);    // 取三位随机数
        courseMember.setId(System.currentTimeMillis() * 1000 + uniqueSuffix);
        courseMember.setCourseId(courseId);
        courseMember.setUserId(userId);
        SysUserVo sysUserVo = sysUserMapper.selectVoById(userId);
        courseMember.setDeptName(deptName);
        if (StringUtils.isBlank(courseMember.getDeptName()) && sysUserVo.getDeptId() != null) {
            SysDeptVo deptVo = sysDeptMapper.selectVoById(sysUserVo.getDeptId());
            courseMember.setDeptName(deptVo.getDeptName());
        }
        courseMember.setName(sysUserVo.getUserName());
        courseMember.setCreateBy(LoginHelper.getUserId());
        courseMember.setCreateTime(new Date());
        courseMemberList.add(courseMember);
    }

    /**
     * 批量添加课程成员
     */
    @Override
    public Boolean addCourseMember(CourseMemberBo courseMemberBo) {
        List<Long> userIdList = courseMemberMapper.selectUserIdList(courseMemberBo.getCourseId());
        Set<Long> existUserIdSet = new HashSet<>(userIdList);
        List<CourseMember> courseMemberList = new ArrayList<>();
        if (courseMemberBo.getUserIds() != null && !courseMemberBo.getUserIds().isEmpty()) {
            for (Long userId : courseMemberBo.getUserIds()) {
                if (existUserIdSet.contains(userId)) {
                    continue;
                }
                addCourseMember(courseMemberList, courseMemberBo.getCourseId(), userId, "");
                existUserIdSet.add(userId);
            }
        }
        if (courseMemberBo.getDeptIds() != null && !courseMemberBo.getDeptIds().isEmpty()) {
            for (Long deptId : courseMemberBo.getDeptIds()) {
                SysDeptVo deptVo = sysDeptMapper.selectVoById(deptId);
                List<Long> list = sysDeptMapper.selectUserIdByDeptId(deptId);
                for (Long userId : list) {
                    if (existUserIdSet.contains(userId)) {
                        continue;
                    }
                    addCourseMember(courseMemberList, courseMemberBo.getCourseId(), userId, deptVo.getDeptName());
                    existUserIdSet.add(userId);
                }
            }
        }

        return courseMemberMapper.insertBatch(courseMemberList);
    }

    /**
     * 批量删除课程成员
     * @param ids 课程成员id集合
     * @return
     */
    @Override
    public Boolean deleteCourseMemberByIds(Collection<Long> ids) {
        return courseMemberMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 查询课程成员
     * @param courseId 课程id
     * @param name 人员名称
     */
    @Override
    public TableDataInfo<CourseMemberVo> selectCourseMemberList(Long courseId, String name, PageQuery pageQuery) {
        Page<CourseMemberVo> result = courseMemberMapper.selectCourseMemberList(pageQuery.build(), courseId, name);

        return TableDataInfo.build(result);
    }
}
