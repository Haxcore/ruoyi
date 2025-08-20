package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.CourseInspectionModifyBo;
import com.supcon.ots.develop.domain.bo.CourseInspectionSearchBo;
import com.supcon.ots.develop.domain.vo.CourseInspectionVo;

/**
 * 课程巡查Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-09
 */
public interface ICourseInspectionService {

    /**
     * 查询课程巡查
     *
     * @param courseInspectionId 主键
     * @return 课程巡查
     */
    CourseInspectionVo queryById(Long courseInspectionId);

    /**
     * 分页查询课程巡查列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课程巡查分页列表
     */
    TableDataInfo<CourseInspectionVo> queryPageList(CourseInspectionSearchBo bo, PageQuery pageQuery);

    /**
     * 修改课程巡查
     *
     * @param bo 课程巡查
     * @return 是否修改成功
     */
    Boolean updateByBo(CourseInspectionModifyBo bo);
}
