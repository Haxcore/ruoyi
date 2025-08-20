package com.supcon.ots.archive.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.util.ObjectUtil;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialInfoVo;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialVo;
import com.supcon.ots.archive.service.IProjectArchiveMaterialService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 项目归档资料
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/archive/projectArchiveMaterial")
public class ProjectArchiveMaterialController extends BaseController {

    private final IProjectArchiveMaterialService projectArchiveMaterialService;

    /**
     * 查询项目归档资料列表
     * @param archiveTime 归档时间
     * @param materialName 资料名
     * @param pageQuery 分页参数
     */
    @SaIgnore
    @SaCheckPermission("archive:projectArchiveMaterial:list")
    @GetMapping("/list")
    public TableDataInfo<ProjectArchiveMaterialVo> list(@RequestParam(required = false) String materialName,
                                                        @RequestParam(required = false) String archiveTime, PageQuery pageQuery) {
        return projectArchiveMaterialService.queryPageList(materialName, archiveTime, pageQuery);
    }

    /**
     * 获取项目归档资料详细列表
     *
     * @param archivesId 主键
     */
    @SaIgnore
    @SaCheckPermission("archive:projectArchiveMaterial:query")
    @GetMapping("/{archivesId}")
    public R<List<ProjectArchiveMaterialInfoVo>> getInfo(@NotNull(message = "主键不能为空") @PathVariable Long archivesId) {
        return R.ok(projectArchiveMaterialService.queryListByProjectId(archivesId));
    }

    /**
     * 生成项目归档资料
     */
    @SaIgnore
    @SaCheckPermission("archive:projectArchiveMaterial:generate")
    @Log(title = "项目归档资料", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/generate/{projectId}")
    public R<Void> generateArchiveMaterials(@PathVariable Long projectId) {
        return toAjax(projectArchiveMaterialService.generateArchiveMaterials(projectId));
    }

    /**
     * 上传其他文件
     *
     * @param file 文件
     */
    @SaCheckPermission("archive:projectArchiveMaterial:upload")
    @Log(title = "项目归档资料", businessType = BusinessType.INSERT)
    @PostMapping(value = "/uploadOtherMaterial/{archivesId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<Void> upload(@RequestPart("file") MultipartFile file, @PathVariable Long archivesId) {
        if (ObjectUtil.isNull(file)) {
            return R.fail("上传文件不能为空");
        }
        return toAjax(projectArchiveMaterialService.uploadFile(file, archivesId));
    }

}
