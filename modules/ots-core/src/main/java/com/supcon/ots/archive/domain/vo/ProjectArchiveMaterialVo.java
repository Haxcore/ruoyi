package com.supcon.ots.archive.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.supcon.ots.archive.domain.ProjectArchiveMaterial;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 项目归档资料视图对象 ots_project_archive_material
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ProjectArchiveMaterial.class)
public class ProjectArchiveMaterialVo implements Serializable {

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
     * 归档号
     */
    private String archiveNo;

    /**
     * 资料名
     */
    private String materialName;

    /**
     * 归档时间
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone="GMT+8")
    private Date archiveTime;

    /**
     * 附件数量
     */
    private Long materialNumber;

}
