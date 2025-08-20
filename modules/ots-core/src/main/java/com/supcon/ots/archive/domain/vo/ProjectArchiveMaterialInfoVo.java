package com.supcon.ots.archive.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.supcon.ots.archive.domain.ProjectArchiveMaterial;
import com.supcon.system.domain.vo.SysOssVo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


/**
 * 项目归档资料视图对象 ots_project_archive_material
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectArchiveMaterial.class)
public class ProjectArchiveMaterialInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目归档id
     */
    private Long archivesId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 资料类型
     */
    private String materialType;

    /**
     * 资料列表
     */
    private List<SysOssVo> materials;

}
