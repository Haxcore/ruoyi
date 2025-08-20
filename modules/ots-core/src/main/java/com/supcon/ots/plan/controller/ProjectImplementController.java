package com.supcon.ots.plan.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.develop.domain.vo.ProjectCoursesVo;
import com.supcon.ots.plan.domain.bo.*;
import com.supcon.ots.plan.domain.vo.ApprovalRecordVo;
import com.supcon.ots.plan.domain.vo.ProjectImplementVo;
import com.supcon.ots.plan.service.IProjectImplementService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 项目实施
 *
 * @author 张卫东
 * @date 2024-04-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/projectImplement")
public class ProjectImplementController extends BaseController {

    private final IProjectImplementService projectImplementService;

    /**
     * 查询当月待实施项目列表
     */
    @SaCheckPermission("ots:projectImplement:unIMplList")
    @GetMapping("/list")
    public TableDataInfo<Map<String, Object>> list(@Validated ProjectImplementSearchBo bo, PageQuery pageQuery) {
        return projectImplementService.queryPageList(bo, pageQuery, true);
    }

    /**
     * 查询所有待实施项目列表
     */
    @SaCheckPermission("ots:projectImplement:unImplAllList")
    @GetMapping("/allList")
    public TableDataInfo<Map<String, Object>> allList(@Validated ProjectImplementSearchBo bo, PageQuery pageQuery) {
        return projectImplementService.queryPageList(bo, pageQuery, false);
    }

    /**
     * 查询实施项目列表
     * @param implDate 实施日期 yyyy-MM
     */
    @SaCheckPermission("ots:projectImplement:list")
    @GetMapping("/implList")
    public R<List<ProjectImplementVo>> implList(@NotBlank(message = "实施日期不能为空") @DateTimeFormat(pattern = "yyyy-MM-dd") String implDate) {
        return R.ok(projectImplementService.queryImplList(implDate));
    }
    /**
     * 查询待实施项目详情
     * @param implDate 实施日期 yyyy-MM-dd
     */
    @SaCheckPermission("ots:projectImplement:info")
    @GetMapping("/project/{projectId}")
    public R<Map<String, Object>> getInfoById(@PathVariable Long projectId, @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date implDate) {
        return R.ok(projectImplementService.queryInfoById(projectId, implDate));
    }

    /**
     * 新增项目实施
     * @param bo 项目实施
     */
    @SaCheckPermission("ots:projectImplement:add")
    @Log(title = "项目实施", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody ProjectImplementAddBo bo) {
        return toAjax(projectImplementService.insertByBo(bo));
    }

    /**
     * 项目变更
     */
    @SaCheckPermission("ots:projectImplement:change")
    @Log(title = "项目实施", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("change")
    public R<Void> addChange(@Validated @RequestBody ProjectImplementChangeBo bo) {
        return toAjax(projectImplementService.insertByBo(bo));
    }

    /**
     * 管理员提交审批
     */
    @SaCheckPermission("ots:projectImplement:submit")
    @PostMapping("submit/{monthlyPlanId}")
    public R<Void> submit(@PathVariable Long monthlyPlanId)  {
        return toAjax(projectImplementService.managerSubmit(monthlyPlanId));
    }

    /**
     * 审批员审批
     */
    @SaCheckPermission("ots:projectImplement:approve")
    @PostMapping("/approverApprove")
    public R<Void> approverApprove(@Validated @RequestBody MonthlyPlanApprovalBo bo) {
        return toAjax(projectImplementService.approverApprove(bo));
    }

    /**
     * 获取审批意见
     */
    @SaCheckPermission("ots:projectImplement:getApprovalOpinion")
    @GetMapping("/getApprovalOpinion/{monthlyPlanId}")
    public R<ApprovalRecordVo> getApprovalOpinion(@NotNull(message = "项目id不能为空")
                                                  @PathVariable Long monthlyPlanId) {
        return R.ok(projectImplementService.getApprovalOpinion(monthlyPlanId));
    }

    /**
     * 发布月度计划
     */
    @SaCheckPermission("ots:projectImplement:publishMonthlyPlan")
    @PostMapping("/publishMonthlyPlan/{MonthlyPlanId}")
    public R<Void> publishYearlyPlan(@NotNull(message = "项目id不能为空") @PathVariable Long MonthlyPlanId) {
        return toAjax(projectImplementService.publishMonthlyPlan(MonthlyPlanId));
    }

    /**
     * 获取变更项目信息
     * @param implDate yyyy-MM
     */
    @SaCheckPermission("ots:projectImplement:publishMonthlyPlan")
    @GetMapping("/getChangeInfos/{implDate}")
    public R<List<Map<String, Object>>> getChangeInfo(@PathVariable String implDate) {
        return R.ok(projectImplementService.getChangeInfo(implDate));
    }

    /**
     * 获取变更项目信息详情
     * @param projectId
     * @param implDate 实施日期 yyyy-MM
     * @return
     */
//    @GetMapping("/getChangeInfoDetail/{projectId}/{implDate}")
//    public R<Map<String, Map<String, Object>>> getChangeInfoDetail(@NotNull(message = "项目id不能为空") @PathVariable Long projectId,
//                                                                   @PathVariable String implDate) {
//        return R.ok(projectImplementService.getChangeInfoDetail(projectId, implDate));
//    }

    /**
     * 获取每天课程数
     * @param implDate yyyy-MM
     */
    @SaCheckPermission("ots:projectImplement:list")
    @GetMapping("/getCourseCount/{implDate}")
    public R<Map<Integer, Long>> getCourseCount(@PathVariable String implDate) {
        return R.ok(projectImplementService.getCourseCount(implDate));
    }


    /**
     * 取消项目变更
     */
    @SaCheckPermission("ots:projectImplement:cancelChange")
    @PostMapping("/cancelChange/{implementChangeId}")
    public R<Void> cancelChange(@NotNull(message = "项目id不能为空") @PathVariable Long implementChangeId) {
        return toAjax(projectImplementService.cancelProjectChange(implementChangeId));
    }

    /**
     * 获取项目实施详细信息
     *
     * @param projectImplementId 主键
     */
    @SaCheckPermission("ots:projectImplement:query")
    @GetMapping("/{projectImplementId}")
    public R<Map<String, Object>> getInfo(@NotNull(message = "主键不能为空") @PathVariable Long projectImplementId) {
        return R.ok(projectImplementService.queryById(projectImplementId));
    }



    /**
     * 修改项目实施
     */
    @SaCheckPermission("ots:projectImplement:edit")
    @Log(title = "项目实施", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@RequestBody ProjectImplementEditBo bo) {
        return toAjax(projectImplementService.updateByBo(bo));
    }

//
    /**
     * 删除项目实施
     *
     * @param projectImplementIds 主键串
     */
    @SaCheckPermission("ots:projectImplement:remove")
    @Log(title = "项目实施", businessType = BusinessType.DELETE)
    @DeleteMapping("/{projectImplementIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] projectImplementIds) {
        return toAjax(projectImplementService.deleteByIds(List.of(projectImplementIds)));
    }

    /**
     * 查询课程列表
     * @param projectId 项目id
     */
    @SaCheckPermission("ots:projectImplement:query")
    @GetMapping("/projectCourses/{projectId}")
    public R<List<ProjectCoursesVo>> getProjectCourseList(@PathVariable Long projectId) {
        return R.ok(projectImplementService.getProjectCourseList(projectId));
    }
}
