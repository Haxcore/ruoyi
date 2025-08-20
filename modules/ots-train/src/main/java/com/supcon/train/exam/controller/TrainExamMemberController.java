package com.supcon.train.exam.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.supcon.common.core.constant.UserConstants;
import com.supcon.common.core.domain.R;
import com.supcon.common.idempotent.annotation.RepeatSubmit;
import com.supcon.common.log.annotation.Log;
import com.supcon.common.log.enums.BusinessType;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.system.domain.SysUser;
import com.supcon.system.domain.vo.SysUserVo;
import com.supcon.system.mapper.SysUserMapper;
import com.supcon.train.exam.domain.bo.TrainExamMemberBo;
import com.supcon.train.exam.domain.vo.TrainExamMemberVo;
import com.supcon.train.exam.service.ITrainExamMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 考试成员
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/exam/member")
public class TrainExamMemberController extends BaseController {

    private final ITrainExamMemberService examMemberService;
    private final SysUserMapper userMapper;

    /**
     * 添加考试成员
     */
    @SaCheckPermission("train:member:add")
    @Log(title = "添加考试成员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addExamMember")
    public R<Void> add(@RequestBody TrainExamMemberBo ExamMemberBo) {
        return toAjax(examMemberService.addExamMember(ExamMemberBo));
    }
    @SaCheckPermission("train:member:adds")
    @Log(title = "批量添加考试成员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping(value = "/addExamMembers")
    public R<Void> add(@RequestBody List<TrainExamMemberBo> examMemberBos) {
        for (TrainExamMemberBo examMemberBo : examMemberBos) {
            // 处理每个 examMemberBo
            if(examMemberBo.getDeptId()!=null){
                //查询部门成员，全部加入
                List<SysUserVo> userVo=userMapper.selectUserList(new LambdaQueryWrapper<SysUser>()
                    .select(SysUser::getUserId, SysUser::getUserName, SysUser::getNickName)
                    .eq(SysUser::getStatus, UserConstants.USER_NORMAL)
                    .eq(ObjectUtil.isNotNull(examMemberBo.getDeptId()), SysUser::getDeptId, examMemberBo.getDeptId()));
                for (SysUserVo vo : userVo) {
                    TrainExamMemberBo ubo= new TrainExamMemberBo();
                    //复制对象属性
                    BeanUtils.copyProperties(examMemberBo, ubo);
                    ubo.setUserId(vo.getUserId());
                    ubo.setName(vo.getNickName());
                    ubo.setDeptId(null);
                    ubo.setType("0");
                    examMemberService.addExamMember(ubo);
                }
            }
            examMemberService.addExamMember(examMemberBo);
        }
        return R.ok(); // 表示成功
    }

    /**
     * 删除考试成员
     */
    @SaCheckPermission("train:member:del")
    @Log(title = "删除考试成员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids){
        return toAjax(examMemberService.deleteExamMemberByIds(List.of(ids)));
    }

    /**
     * 查询考试成员
     */
    @GetMapping(value = "/selectList")
    public TableDataInfo<TrainExamMemberVo> selectList(TrainExamMemberBo ExamMemberBo, PageQuery pageQuery) {
        return examMemberService.selectExamMemberList(ExamMemberBo,pageQuery);
    }
}
