package com.supcon.ots.develop.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.develop.domain.bo.CourseImplementRecordBo;
import com.supcon.ots.develop.domain.bo.TeacherClassHourSaveBo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordDetailVo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordVo;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import com.supcon.system.domain.vo.SysOssUploadVo;
import com.supcon.system.domain.vo.SysOssVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 课程实施记录Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
public interface ICourseImplementRecordService {

    /**
     * 上传培训签到表
     *
     * @param implementRecordId 课程实施记录id
     * @param file       培训签到表ossId串
     * @return
     */
    SysOssUploadVo uploadTrainingSignInSheet(Long implementRecordId, MultipartFile file);

    /**
     *
     * @param implementRecordId 课程实施记录id
     * @param file 培训照片表ossId串
     * @return
     */
    SysOssUploadVo uploadTrainingPhotos(Long implementRecordId, MultipartFile file);

    /**
     * 查询课程实施记录详情信息
     * @param courseImplementRecordBo courseImplementRecordBo
     * @return
     */
    CourseImplementRecordVo queryCourseImplementRecordInfo(CourseImplementRecordBo courseImplementRecordBo);

    /**
     * 查询课程列表
     * @param projectId 项目id
     * @return
     */
    List<ProjectCoursesVo> queryProjectCourses(Long projectId);

    /**
     * 获取培训签到表
     * @param implementRecordId 实施记录id
     * @return oss对象存储主键串
     */
    List<SysOssVo> getSignInSheet(Long implementRecordId);

    /**
     * 查询已实施的记录
     * @param projectId
     * @param pageQuery
     * @return
     */
    TableDataInfo<CourseImplementRecordDetailVo> queryPageList(Long projectId, PageQuery pageQuery);

    /**
     * 获取培训照片
     * @param implementRecordId 实施记录id
     * @return oss对象存储主键串
     */
    List<SysOssVo> TrainingPhotos(Long implementRecordId);

    /**
     * 保存讲师课时
     * @param projectId 项目id
     * @param bos
     * @return
     */
    Boolean saveTeacherClassHour(Long projectId, Long courseId, List<TeacherClassHourSaveBo> bos);

    /**
     * 提交实施记录
     * @param implementRecordId 实施记录id
     * @return
     */
    Boolean submitImplRecord(Long implementRecordId);

    /**
     * 删除签到表
     * @param implementRecordId
     * @param ossIds
     * @return
     */
    int deleteSignInSheet(Long implementRecordId, Long[] ossIds);

    int deleteTrainingPhotos(Long implementRecordId, Long[] ossIds);
}
