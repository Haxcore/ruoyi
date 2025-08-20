package com.supcon.train.exam.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.train.exam.domain.TrainExamMember;
import com.supcon.train.exam.domain.bo.TrainExamMemberBo;
import com.supcon.train.exam.domain.vo.TrainExamMemberVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;
@Mapper
public interface TrainExamMemberMapper extends BaseMapperPlus<TrainExamMember, TrainExamMemberVo> {


    default Page<TrainExamMemberVo> selectExamMemberList(TrainExamMemberBo bo, PageQuery page){

        Map<String,Object> params= bo.getParams();

        LambdaQueryWrapper<TrainExamMember> lqw = Wrappers.lambdaQuery();

        lqw.like(StringUtils.isNotBlank(bo.getName()),TrainExamMember::getName,bo.getName());

        lqw.eq(StringUtils.isNotBlank(bo.getType()),TrainExamMember::getType,bo.getType());

        lqw.eq(StringUtils.isNotBlank(bo.getExamId().toString()),TrainExamMember::getExamId,bo.getExamId());

        return this.selectVoPage(page.build(),lqw);
    }

    int countMemberUser(Long id);

    public Page<TrainExamMemberVo>  getExamMemberList(Page<Object> build,TrainExamMemberBo bo);
}
