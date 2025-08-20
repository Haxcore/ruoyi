package com.supcon.train.exam.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.TrainExamError;
import com.supcon.train.exam.domain.bo.TrainExamErrorBo;
import com.supcon.train.exam.domain.vo.TrainExamErrorVo;
import com.supcon.train.exam.mapper.TrainExamErrorMapper;
import com.supcon.train.exam.service.ITrainExamErrorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrainExamErrorImpl extends ServiceImpl<TrainExamErrorMapper, TrainExamError> implements ITrainExamErrorService {

    @Override
    public TableDataInfo<TrainExamErrorVo> list(TrainExamErrorBo bo, PageQuery pageQuery) {

        Page<TrainExamErrorVo> result = baseMapper.getExamErrorList(pageQuery.build(),bo.getExamId(),bo.getUserName(),bo.getErrorRelease());

        return TableDataInfo.build(result);
    }

    @Override
    public boolean add(TrainExamErrorBo bo) {

        TrainExamError tee= MapstructUtils.convert(bo, TrainExamError.class);

        return baseMapper.insertOrUpdate(tee);
    }

    @Override
    public boolean release(TrainExamErrorBo bo) {

        TrainExamError tee= baseMapper.selectById(bo.getId());

        tee.setErrorRelease(true);

        return baseMapper.insertOrUpdate(tee);
    }

    private LambdaQueryWrapper<TrainExamError> buildQueryWrapper(TrainExamErrorBo bo) {

        LambdaQueryWrapper<TrainExamError> lqw = Wrappers.lambdaQuery();
        return lqw;
    }
}
