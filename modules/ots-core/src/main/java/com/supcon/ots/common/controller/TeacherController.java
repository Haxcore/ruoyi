package com.supcon.ots.common.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.common.domain.bo.TeacherAddBo;
import com.supcon.ots.common.domain.bo.TeacherUpdateBo;
import com.supcon.ots.common.domain.vo.TeacherVo;
import com.supcon.ots.common.service.ITeacherService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 讲师
 *
 * @author ZhangWeiDong
 * @date 2024-10-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/common/teacher")
public class TeacherController extends BaseController {

    private final ITeacherService teacherService;

    /**
     * 查询讲师列表
     * @param teacherName 讲师名
     * @param teacherType 讲师类型
     * @param teacherCode 讲师编码
     * @param pageQuery 分页查询参数
     * @return
     */
    @SaCheckPermission("common:teacher:list")
    @GetMapping("/list")
    public TableDataInfo<TeacherVo> list(@RequestParam(required = false) String teacherName,
                                         @RequestParam(required = false) String teacherType,
                                         @RequestParam(required = false) String teacherCode,
                                         PageQuery pageQuery) {
        return teacherService.queryPageList(teacherName, teacherType, teacherCode, pageQuery);
    }


    /**
     * 导入讲师
     * @param userIds 用户ids
     * @return
     */
    @PostMapping("/importTeacher")
    @Log(title = "讲师", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @SaCheckPermission("common:teacher:import")
    public R<Void> importTeacher(@NotEmpty(message = "用户id列表不能为空") Long[] userIds) {
        return toAjax(teacherService.importTeacherFromSysUser(userIds));
    }

    /**
     * 新增外部讲师
     */
    @SaCheckPermission("common:teacher:add")
    @Log(title = "讲师", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody TeacherAddBo bo) {
        return toAjax(teacherService.insertByBo(bo));
    }


    /**
     * 获取讲师详细信息
     *
     * @param teacherId 主键
     */
    @SaCheckPermission("common:teacher:query")
    @GetMapping("/{teacherId}")
    public R<TeacherVo> getInfo(@NotNull(message = "主键不能为空")
                                @PathVariable Long teacherId) {
        return R.ok(teacherService.queryById(teacherId));
    }

    /**
     * 修改讲师
     */
    @SaCheckPermission("common:teacher:edit")
    @Log(title = "讲师", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated @RequestBody TeacherUpdateBo bo) {
        return toAjax(teacherService.updateByBo(bo));
    }

    /**
     * 删除讲师
     *
     * @param teacherIds 主键串
     */
    @SaCheckPermission("common:teacher:remove")
    @Log(title = "讲师", businessType = BusinessType.DELETE)
    @DeleteMapping("/{teacherIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] teacherIds) {
        return toAjax(teacherService.deleteWithValidByIds(List.of(teacherIds)));
    }

}
