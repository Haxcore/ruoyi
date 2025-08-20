package com.supcon.train.exam.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.TrainExamMember;
import com.supcon.train.exam.domain.bo.TrainExamMemberBo;
import com.supcon.train.exam.domain.vo.TrainExamMemberVo;
import com.supcon.train.exam.mapper.TrainExamMemberMapper;
import com.supcon.train.exam.service.ITrainExamMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainExamMemberServiceImpl extends ServiceImpl<TrainExamMemberMapper, TrainExamMember> implements ITrainExamMemberService {

    @Override
    public boolean addExamMember(TrainExamMemberBo bo) {
        long count=baseMapper.selectCount(
            new LambdaQueryWrapper<TrainExamMember>()
                .eq(bo.getUserId()!=null,TrainExamMember::getUserId, bo.getUserId())
                .eq(bo.getDeptId()!=null,TrainExamMember::getDeptId, bo.getDeptId())
                .eq(bo.getExamId()!=null,TrainExamMember::getExamId, bo.getExamId()));
        if(count>0){
            return false;
        }
        TrainExamMember trainExamMember = MapstructUtils.convert(bo, TrainExamMember.class);

        return baseMapper.insertOrUpdate(trainExamMember);
    }

    @Override
    public boolean deleteExamMemberByIds(List<Long> ids) {
        return baseMapper.deleteByIds(ids)>0;
    }

    @Override
    public TableDataInfo<TrainExamMemberVo> selectExamMemberList(TrainExamMemberBo bo, PageQuery pageQuery) {
        Page<TrainExamMemberVo> result =baseMapper.selectExamMemberList(bo,pageQuery);
        return TableDataInfo.build(result);
    }
}
