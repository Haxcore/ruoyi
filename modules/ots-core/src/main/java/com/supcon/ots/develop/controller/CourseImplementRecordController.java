package com.supcon.ots.develop.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.bo.CourseImplementRecordBo;
import com.supcon.ots.develop.domain.bo.TeacherClassHourSaveBo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordDetailVo;
import com.supcon.ots.develop.domain.vo.CourseImplementRecordVo;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import com.supcon.ots.develop.service.ICourseImplementRecordService;
import com.supcon.system.domain.vo.SysOssUploadVo;
import com.supcon.system.domain.vo.SysOssVo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 课程实施记录
 *
 * @author ZhangWeiDong
 * @date 2024-10-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/develop/courseImplementRecord")
public class CourseImplementRecordController extends BaseController {

    private final ICourseImplementRecordService courseImplementRecordService;

    /**
     * 查询已发布的项目实施记录
     */
    @SaCheckPermission("develop:courseImplementRecord:list")
    @GetMapping("/list/{projectId}")
    public TableDataInfo<CourseImplementRecordDetailVo> list(@PathVariable Long projectId, PageQuery pageQuery) {
        return courseImplementRecordService.queryPageList(projectId, pageQuery);
    }


    /**
     * 获取项目课程列表、批次
     */
    @GetMapping("/projectCourses/{projectId}")
    @SaCheckPermission("develop:courseImplementRecord:query")
    public R<List<ProjectCoursesVo>> queryProjectCourses(@PathVariable Long projectId) {
        return R.ok(courseImplementRecordService.queryProjectCourses(projectId));
    }

    /**
     * 获取课程实施记录详细信息
     *
     * @param courseImplementRecordBo 查询条件
     */
    @SaCheckPermission("develop:courseImplementRecord:query")
    @GetMapping
    public R<CourseImplementRecordVo> getInfo(@Validated CourseImplementRecordBo courseImplementRecordBo) {
        return R.ok(courseImplementRecordService.queryCourseImplementRecordInfo(courseImplementRecordBo));
    }


    /**
     * 上传培训签到表
     * @param implementRecordId 实施记录id
     * @param file              签到表
     * @return 是否成功
     */
    @SaCheckPermission("develop:courseImplementRecord:uploadSignInSheet")
    @Log(title = "课程实施记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/uploadSignInSheet/{implementRecordId}")
    public R<SysOssUploadVo> uploadTrainingSignInSheet(@PathVariable @NotNull(message = "实施记录id不能为空") Long implementRecordId,
                                                       @NotNull(message = "上传文件不能为空") @RequestPart("file") MultipartFile file) {
        return R.ok(courseImplementRecordService.uploadTrainingSignInSheet(implementRecordId, file));
    }

    /**
     * 获取培训签到表
     */
    @GetMapping("/signInSheet/{implementRecordId}")
    @SaCheckPermission("develop:courseImplementRecord:querySignInSheet")
    public R<List<SysOssVo>> getSignInSheet(@PathVariable Long implementRecordId) {
        return R.ok(courseImplementRecordService.getSignInSheet(implementRecordId));
    }

    /**
     * 删除培训签到表
     */
    @Log(title = "课程实施记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/signInSheet/{implementRecordId}/{ossIds}")
    @SaCheckPermission("develop:courseImplementRecord:deleteSignInSheet")
    public R<Void> deleteSignInSheet(@PathVariable Long implementRecordId,
                                     @NotEmpty(message = "主键不能为空")
                                     @PathVariable Long[] ossIds) {
        return toAjax(courseImplementRecordService.deleteSignInSheet(implementRecordId, ossIds));
    }

    /**
     * 删除培训照片
     */
    @Log(title = "课程实施记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/trainingPhotos/{implementRecordId}/{ossIds}")
    @SaCheckPermission("develop:courseImplementRecord:deleteTrainingPhotos")
    public R<Void> deleteTrainingPhotos(@PathVariable Long implementRecordId,
                                        @NotEmpty(message = "主键不能为空")
                                        @PathVariable Long[] ossIds) {
        return toAjax(courseImplementRecordService.deleteTrainingPhotos(implementRecordId, ossIds));
    }


    /**
     * 获取培训图片或视频
     */
    @GetMapping("/trainingPhotos/{implementRecordId}")
    @SaCheckPermission("develop:courseImplementRecord:queryTrainingPhotos")
    public R<List<SysOssVo>> getTrainingPhotos(@PathVariable Long implementRecordId) {
        return R.ok(courseImplementRecordService.TrainingPhotos(implementRecordId));
    }

    /**
     * 上传培训照片或视频
     */
    @SaCheckPermission("develop:courseImplementRecord:uploadTrainingPhotos")
    @Log(title = "课程实施记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/uploadTrainingPhotos/{implementRecordId}")
    public R<SysOssUploadVo> uploadTrainingPhotos(@PathVariable @NotNull(message = "实施记录id不能为空") Long implementRecordId,
                                                  @NotNull(message = "上传文件不能为空") @RequestPart("file") MultipartFile file) {
        return R.ok(courseImplementRecordService.uploadTrainingPhotos(implementRecordId, file));
    }

    /**
     * 保存讲师课时
     *
     * @param bos
     * @return
     */
    @SaCheckPermission("develop:courseImplementRecord:saveTeacherClassHour")
    @Log(title = "课程实施记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/saveTeacherClassHour/{projectId}/{courseId}")
    public R<Void> saveTeacherClassHour(@PathVariable Long projectId,
                                        @PathVariable Long courseId,
                                        @Valid @RequestBody @NotEmpty(message = "讲师课时不能为空") List<TeacherClassHourSaveBo> bos) {
        return toAjax(courseImplementRecordService.saveTeacherClassHour(projectId, courseId, bos));
    }

    /**
     * 提交实施记录
     */
    @PutMapping("/submitImplRecord/{implementRecordId}")
    @Log(title = "课程实施记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @SaCheckPermission("develop:courseImplementRecord:submitImplRecord")
    public R<Void> submitImplRecord(@PathVariable Long implementRecordId) {
        return toAjax(courseImplementRecordService.submitImplRecord(implementRecordId));
    }
}
