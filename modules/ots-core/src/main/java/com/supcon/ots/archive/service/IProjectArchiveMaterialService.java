package com.supcon.ots.archive.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialInfoVo;
import com.supcon.ots.archive.domain.vo.ProjectArchiveMaterialVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 项目归档资料Service接口
 *
 * @author ZhangWeiDong
 * @date 2024-10-28
 */
public interface IProjectArchiveMaterialService {

    /**
     * 查询项目归档资料
     *
     * @param archivesId 主键
     * @return 项目归档资料
     */
    ProjectArchiveMaterialInfoVo queryById(Long archivesId);

    /**
     * 分页查询项目归档资料列表
     *
     * @param materialName 资料名
     * @param archiveTime 归档时间
     * @param pageQuery 分页参数
     * @return 项目归档资料分页列表
     */
    TableDataInfo<ProjectArchiveMaterialVo> queryPageList(String materialName, String archiveTime, PageQuery pageQuery);

    /**
     * 获取归档资料详情列表
     * @param archivesId 归档id
     * @return
     */
    List<ProjectArchiveMaterialInfoVo> queryListByProjectId(Long archivesId);

    /**
     * 生成归档资料
     * @param projectId 项目id
     * @return
     */
    boolean generateArchiveMaterials(Long projectId);

    boolean uploadFile(MultipartFile file, Long archivesId);
}
