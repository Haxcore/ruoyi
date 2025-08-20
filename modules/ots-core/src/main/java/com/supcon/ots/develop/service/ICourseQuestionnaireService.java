package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireAddBo;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireBo;
import com.supcon.ots.develop.domain.bo.CourseQuestionnaireEditBo;
import com.supcon.ots.develop.domain.vo.CourseQuestionnaireVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 课程问卷Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-09-06
 */
public interface ICourseQuestionnaireService {

    /**
     * 查询课程问卷
     *
     * @param questionnaireId 主键
     * @return 课程问卷
     */
    CourseQuestionnaireVo queryById(Long questionnaireId);

    /**
     * 分页查询课程问卷列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课程问卷分页列表
     */
    TableDataInfo<CourseQuestionnaireVo> queryPageList(CourseQuestionnaireBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的课程问卷列表
     *
     * @param bo 查询条件
     * @return 课程问卷列表
     */
    List<CourseQuestionnaireVo> queryList(CourseQuestionnaireBo bo);

    /**
     * 新增课程问卷
     *
     * @param bo 课程问卷
     * @return 是否新增成功
     */
    Boolean insertByBo(CourseQuestionnaireAddBo bo);

    /**
     * 修改课程问卷
     *
     * @param bo 课程问卷
     * @return 是否修改成功
     */
    Boolean updateByBo(CourseQuestionnaireEditBo bo);

    /**
     * 校验并批量删除课程问卷信息
     *
     * @param ids     待删除的主键集合
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids);

    /**
     * 查询项目问卷列表
     * @param projectId
     * @return
     */
    List<CourseQuestionnaireVo> queryListByPjId(Long projectId);

    /**
     * 获取课程内容统计信息
     * @param projectId 项目id
     * @return
     */
    Map<String, List<?>> getCourseContentStatistics(Long projectId);

    /**
     * 获取雷达图统计信息
     * @param projectId 项目Id
     * @return
     */
    Map<String, Object> getRadarChartStatistics(Long projectId);
}
