package com.supcon.ots.common.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.common.domain.bo.TeacherAddBo;
import com.supcon.ots.common.domain.bo.TeacherUpdateBo;
import com.supcon.ots.common.domain.vo.TeacherVo;

import java.util.List;

/**
 * 讲师Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
public interface ITeacherService {

    /**
     * 查询讲师
     *
     * @param teacherId 主键
     * @return 讲师
     */
    TeacherVo queryById(Long teacherId);

    /**
     * 分页查询讲师列表
     *
     * @param teacherName 讲师姓名
     * @param teacherType 讲师类型
     * @param teacherCode 讲师编码
     * @param pageQuery 分页参数
     * @return 讲师分页列表
     */
    TableDataInfo<TeacherVo> queryPageList(String teacherName, String teacherType, String teacherCode, PageQuery pageQuery);

    /**
     * 新增讲师
     *
     * @param bo 讲师
     * @return 是否新增成功
     */
    Boolean insertByBo(TeacherAddBo bo);

    /**
     * 修改讲师
     *
     * @param bo 讲师
     * @return 是否修改成功
     */
    Boolean updateByBo(TeacherUpdateBo bo);

    /**
     * 校验并批量删除讲师信息
     *
     * @param ids     待删除的主键集合
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(List<Long> ids);

    /**
     * 导入讲师
     * @param userIds 用户id
     * @return
     */
    Boolean importTeacherFromSysUser(Long[] userIds);

}
