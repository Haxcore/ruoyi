package com.supcon.train.exam.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.train.exam.domain.TrainExamMember;
import com.supcon.train.exam.domain.bo.TrainExamMemberBo;
import com.supcon.train.exam.domain.vo.TrainExamMemberVo;

import java.util.List;

public interface ITrainExamMemberService extends IService<TrainExamMember> {

    boolean addExamMember(TrainExamMemberBo examMemberBo);

    boolean deleteExamMemberByIds(List<Long> ids);

    TableDataInfo<TrainExamMemberVo> selectExamMemberList(TrainExamMemberBo examMemberBo, PageQuery pageQuery);
}
