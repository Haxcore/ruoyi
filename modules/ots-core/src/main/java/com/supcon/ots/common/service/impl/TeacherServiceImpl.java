package com.supcon.ots.common.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.common.constants.TeacherType;
import com.supcon.ots.common.domain.Teacher;
import com.supcon.ots.common.domain.bo.TeacherAddBo;
import com.supcon.ots.common.domain.bo.TeacherUpdateBo;
import com.supcon.ots.common.domain.vo.TeacherVo;
import com.supcon.ots.common.mapper.TeacherMapper;
import com.supcon.ots.common.service.ITeacherService;
import com.supcon.system.service.ISysRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 讲师Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
@RequiredArgsConstructor
@Service
public class TeacherServiceImpl implements ITeacherService {

    private final TeacherMapper baseMapper;

    private final ISysRoleService roleService;


    /**
     * 查询讲师
     *
     * @param teacherId 主键
     * @return 讲师
     */
    @Override
    public TeacherVo queryById(Long teacherId) {
        return baseMapper.selectTeacherVoById(teacherId);
    }

    /**
     * 分页查询讲师列表
     *
     * @param teacherName 讲师姓名
     * @param teacherType 讲师类型
     * @param teacherCode 讲师编码
     * @param pageQuery   分页参数
     * @return 讲师分页列表
     */
    @Override
    public TableDataInfo<TeacherVo> queryPageList(String teacherName, String teacherType, String teacherCode, PageQuery pageQuery) {
        //构造查询条件
        Page<TeacherVo> result = baseMapper.selectTeacherPageList(pageQuery.build(), teacherName, teacherType, teacherCode);
        return TableDataInfo.build(result);
    }

    /**
     * 新增讲师
     *
     * @param bo 讲师
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TeacherAddBo bo) {
        Teacher teacher = MapstructUtils.convert(bo, Teacher.class);
        String teacherCode = teacher.getTeacherCode();

        Long count = baseMapper.selectCountByTeacherCode(teacherCode);

        if (count > 0) {
            throw new BaseException("讲师编号不能重复");
        }

        teacher.setTeacherType(TeacherType.EXTERNAL_TEACHER);
        return baseMapper.insert(teacher) > 0;
    }

    /**
     * 修改讲师
     *
     * @param bo 讲师
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TeacherUpdateBo bo) {
        TeacherVo teacherVo = baseMapper.selectTeacherVoById(bo.getTeacherId());

        if (!TeacherType.EXTERNAL_TEACHER.equals(teacherVo.getTeacherType())) {
            throw new BaseException("内部讲师信息请到用户管理模块修改");
        }

        Teacher update = MapstructUtils.convert(bo, Teacher.class);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 校验并批量删除讲师信息
     *
     * @param ids 待删除的主键集合
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(List<Long> ids) {
        ids = new ArrayList<>(ids);
        boolean flag = true;
        List<TeacherVo> teacherVos = baseMapper.selectTeacherListByIds(ids);
        List<Long> externalTeacherList = teacherVos.stream().filter(teacherVo -> TeacherType.EXTERNAL_TEACHER.equals(teacherVo.getTeacherType())).map(TeacherVo::getTeacherId).toList();
        if (!externalTeacherList.isEmpty()) {
            flag = baseMapper.deleteBatchIds(externalTeacherList) > 0 && flag;
        }
        ids.removeAll(externalTeacherList);
        if (!ids.isEmpty()) {
            flag = roleService.deleteAuthUsers(1777214937959993345L, ids.toArray(new Long[0])) > 0 && flag;
        }
        return flag;
    }

    /**
     * 导入讲师
     *
     * @param userIds 用户id
     * @return
     */
    @Override
    public Boolean importTeacherFromSysUser(Long[] userIds) {

//        List<TeacherVo> teacherVos = baseMapper.selectTeacherVoByIds(userIds);

        roleService.checkRoleDataScope(1777214937959993345L);

        return roleService.insertAuthUsers(1777214937959993345L, userIds) > 0;
    }

}
