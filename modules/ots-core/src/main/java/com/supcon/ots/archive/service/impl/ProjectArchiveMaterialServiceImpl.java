package com.supcon.ots.archive.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.exception.base.BaseException;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.archive.annotation.Comment;
import com.supcon.ots.archive.domain.ProjectArchiveMaterial;
import com.supcon.ots.archive.domain.vo.ImplementRecordVo;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialFile;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialInfoVo;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialVo;
import com.supcon.ots.archive.mapper.ProjectArchiveMaterialMapper;
import com.supcon.ots.archive.service.IProjectArchiveMaterialService;
import com.supcon.ots.develop.constants.ProjectBasicInfoStatus;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import com.supcon.ots.develop.domain.vo.StudentTranscriptVo;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.supcon.system.domain.vo.SysDictDataVo;
import com.supcon.system.domain.vo.SysOssVo;
import com.supcon.system.mapper.SysDictDataMapper;
import com.supcon.system.service.ISysOssService;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.data.RowRenderData;
import com.deepoove.poi.data.Rows;
import com.deepoove.poi.data.TableRenderData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 项目归档资料Service业务层处理
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@RequiredArgsConstructor
@Service
public class ProjectArchiveMaterialServiceImpl implements IProjectArchiveMaterialService {

    private final ProjectArchiveMaterialMapper baseMapper;

    private final ISysOssService ossService;

    private final ProjectBasicInfoMapper projectBasicInfoMapper;

    private final SysDictDataMapper sysDictDataMapper;


    /**
     * 查询项目归档资料
     *
     * @param archivesId 主键
     * @return 项目归档资料
     */
    @Override
    public ProjectArchiveMaterialInfoVo queryById(Long archivesId){
        return baseMapper.selectVoById(archivesId);
    }

    /**
     * 分页查询项目归档资料列表
     *
     * @param materialName 资料名
     * @param archiveTime 归档时间
     * @param pageQuery 分页参数
     * @return 项目归档资料分页列表
     */
    @Override
    public TableDataInfo<ProjectArchiveMaterialVo> queryPageList(String materialName, String archiveTime, PageQuery pageQuery) {
        Page<ProjectArchiveMaterialVo> result = baseMapper.selectInfoVoPage(pageQuery.build(), materialName, archiveTime);
        return TableDataInfo.build(result);
    }

    /**
     * 获取归档资料详情列表
     *
     * @param archivesId 归档id
     * @return
     */
    @Override
    public List<ProjectArchiveMaterialInfoVo> queryListByProjectId(Long archivesId) {

        ProjectArchiveMaterial projectArchiveMaterial = baseMapper.selectById(archivesId);
        List<ProjectArchiveMaterialInfoVo> result = new ArrayList<>();

        ProjectArchiveMaterialFile projectArchiveMaterialFile = BeanUtil.copyProperties(projectArchiveMaterial, ProjectArchiveMaterialFile.class);
        Class<ProjectArchiveMaterialFile> projectArchiveMaterialFileClass = ProjectArchiveMaterialFile.class;
        Field[] fields = projectArchiveMaterialFileClass.getDeclaredFields();

        List<Long> fileIds = Arrays.stream(Arrays.stream(fields).map(field -> {
            try {
                return (String) field.get(projectArchiveMaterialFile);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }).collect(Collectors.joining(",")).split(",")).filter(e -> !"null".equals(e) && StringUtils.isNotBlank(e)).map(Long::parseLong).toList();
        List<SysOssVo> sysOssVos = ossService.listByIds(fileIds);

        for (Field field : fields) {
            field.setAccessible(true);
            List<Long> values;
            try {
                Object o = field.get(projectArchiveMaterialFile);
                if (Objects.isNull(o)) {
                    continue;
                }
                values = Arrays.stream(((String) o).split(",")).filter(StringUtils::isNotBlank).map(Long::parseLong).toList();
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            ProjectArchiveMaterialInfoVo projectArchiveMaterialInfoVo = new ProjectArchiveMaterialInfoVo();
            projectArchiveMaterialInfoVo.setArchivesId(projectArchiveMaterial.getArchivesId());
            projectArchiveMaterialInfoVo.setProjectId(projectArchiveMaterial.getProjectId());
            projectArchiveMaterialInfoVo.setMaterialType(field.getAnnotation(Comment.class).value());
            projectArchiveMaterialInfoVo.setMaterials(sysOssVos.stream().filter(oss -> values.contains(oss.getOssId())).toList());
            result.add(projectArchiveMaterialInfoVo);
        }
        return result;
    }

    /**
     * 生成归档资料
     *
     * @param projectId 项目id
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean generateArchiveMaterials(Long projectId) {
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(projectId);
        if (!ProjectBasicInfoStatus.PROJECT_TO_BE_ARCHIVE.equals(projectBasicInfo.getStatus())) {
            throw new BaseException("项目状态有误，无法归档");
        }


        ProjectArchiveMaterial projectArchiveMaterial = new ProjectArchiveMaterial();
        List<SysDictDataVo> otsTeachingPosition = sysDictDataMapper.selectDictDataByType("ots_teaching_position");

        int materialNumber = 0;

        //生成培训需求及实施计划

        projectBasicInfo.setTeachingLocation(getTeachingLocation(otsTeachingPosition, projectBasicInfo.getTeachingLocation()));
        XWPFTemplate template = XWPFTemplate.compile(
            Objects.requireNonNull(ClassLoader.getSystemClassLoader().getResourceAsStream("templates/培训需求分析及实施计划.docx"))
        );  // 读取模板内容
        template.render(projectBasicInfo);
        File tempFile = FileUtil.createTempFile("MS-3-EDCC-004-01 培训需求分析及实施计划",".docx", true);
        try {
            template.writeAndClose(new FileOutputStream(tempFile));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SysOssVo upload = ossService.upload(tempFile);
        Long ossId = upload.getOssId();

        projectArchiveMaterial.setTrainingDemand(ossId.toString());
        materialNumber++;
        tempFile.deleteOnExit();




        //生成项目实时通知
        //获取课程实施通知列表
        List<ImplementRecordVo> implementRecordVos = baseMapper.selectCourseImplementList(projectId);
        StringBuilder implementNotice = new StringBuilder();
        StringBuilder signInSheet = new StringBuilder();
        StringBuilder trainingPhotos = new StringBuilder();
        for (ImplementRecordVo implementRecordVo : implementRecordVos) {
            template = XWPFTemplate.compile(
                Objects.requireNonNull(ClassLoader.getSystemClassLoader().getResourceAsStream("templates/培训项目实施通知.docx"))
            );

            List<StudentTranscriptVo> studentTranscriptVos = implementRecordVo.getStudentTranscriptVos();
            TableRenderData tableRenderData = new TableRenderData();
            RowRenderData tableHeader = Rows.of("序号" ,"据点", "部门", "工号", "姓名", "序号" ,"据点", "部门", "工号", "姓名").center().create();
            tableRenderData.addRow(tableHeader);
            for (int i = 0; i < studentTranscriptVos.size() / 2; i++) {
                StudentTranscriptVo first = studentTranscriptVos.get(i * 2);
                StudentTranscriptVo second = studentTranscriptVos.get(i * 2 + 1);
                RowRenderData rowRenderData = Rows.of(String.valueOf(i * 2 + 1), "DCC", first.getDeptName(), first.getUsername(), first.getNickName(), String.valueOf(i * 2 + 2), "DCC", second.getDeptName(), second.getUsername(), second.getNickName()).center().create();
                tableRenderData.addRow(rowRenderData);
            }


            implementRecordVo.setTeachingLocation(getTeachingLocation(otsTeachingPosition, implementRecordVo.getTeachingLocation()));
            Map<String, Object> renderData = BeanUtil.beanToMap(implementRecordVo);
            renderData.put("table", tableRenderData);
            template.render(renderData);
            tempFile = FileUtil.createTempFile(String.format("MS-3-EDCC-004-04 培训项目实施通知%s月", DateUtil.format(implementRecordVo.getTrainingDate(), "MM")),".docx", true);

            try {
                template.writeAndClose(new FileOutputStream(tempFile));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            implementNotice.append(ossService.upload(tempFile).getOssId()).append(",");
            signInSheet.append(implementRecordVo.getSignInSheet()).append(",");
            trainingPhotos.append(implementRecordVo.getTrainingPhotos()).append(",");
            tempFile.deleteOnExit();
        }
        if (!implementRecordVos.isEmpty()) {
            projectArchiveMaterial.setTrainingImplementNotice(implementNotice.substring(0, implementNotice.length() - 1));
            materialNumber += implementRecordVos.size();
        }

        //保存签到表
        if (!signInSheet.isEmpty()) {
            String signInSheets = signInSheet.substring(0, signInSheet.length() - 1);
            projectArchiveMaterial.setTrainingSignInSheet(signInSheets);
            materialNumber += signInSheets.split(",").length;
        }

        //TODO 生成培训成绩单

        //TODO 生成讲师登记表

        //保存培训照片或录像
        if (!trainingPhotos.isEmpty()) {
            String trainingPhotosStr = trainingPhotos.substring(0, trainingPhotos.length() - 1);
            projectArchiveMaterial.setTrainingPhotos(trainingPhotosStr);
            materialNumber += trainingPhotosStr.split(",").length;
        }


        //TODO 生成培训项目清单




        projectArchiveMaterial.setProjectId(projectBasicInfo.getProjectId());
        projectArchiveMaterial.setArchiveNo(String.format("%s-%s-001", projectBasicInfo.getSubject(), projectBasicInfo.getYear()));
        projectArchiveMaterial.setMaterialName(String.format("%s归档资料", projectBasicInfo.getProjectName()));
        projectArchiveMaterial.setArchiveTime(new Date());
        projectArchiveMaterial.setMaterialNumber(materialNumber);
        baseMapper.insert(projectArchiveMaterial);


        //修改项目状态
        projectBasicInfoMapper.update(
            Wrappers.<ProjectBasicInfo>lambdaUpdate()
                .set(ProjectBasicInfo::getStatus, ProjectBasicInfoStatus.PROJECT_ARCHIVED)
                .eq(ProjectBasicInfo::getProjectId, projectId)
        );

        return true;
    }

    @Override
    public boolean uploadFile(MultipartFile file, Long archivesId) {
        SysOssVo oss = ossService.upload(file, "");
        if (Objects.isNull(oss)) {
            throw new BaseException("上传文件失败");
        }
        ProjectArchiveMaterial projectArchiveMaterial = baseMapper.selectById(archivesId);
        if (Objects.isNull(projectArchiveMaterial.getOtherMaterial())) {
            projectArchiveMaterial.setOtherMaterial(String.valueOf(oss.getOssId()));
        } else {
            projectArchiveMaterial.setOtherMaterial(projectArchiveMaterial.getOtherMaterial() + "," + oss.getOssId());
        }
        return baseMapper.updateById(projectArchiveMaterial) > 0;
    }

    private String getTeachingLocation(List<SysDictDataVo> otsTeachingPosition, String teachingLocation) {
        if (Objects.nonNull(teachingLocation)) {
            List<String> teachingLocations = Arrays.stream(teachingLocation.split(",")).toList();
            return otsTeachingPosition.stream().filter(e -> teachingLocations.contains(e.getDictValue())).map(SysDictDataVo::getDictLabel).collect(Collectors.joining(","));
        }
        return null;
    }
}
