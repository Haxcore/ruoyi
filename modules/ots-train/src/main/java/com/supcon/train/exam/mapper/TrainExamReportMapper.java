package com.supcon.train.exam.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.mybatis.core.mapper.BaseMapperPlus;
import com.supcon.train.exam.domain.TrainExamReport;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TrainExamReportMapper extends BaseMapperPlus<TrainExamReport, TrainExamReportVo> {

    TrainExamReportVo selectReportDetail(@Param("rid")Long rid);

    /**
     * 查询报告列表
     * @param build 分页配置
     * @param eid   考试id
     * @param name  用户名称
     * @param deptName 部门名称
     * @param uid   用户id
     * @return 分页数据
     */
    Page<TrainExamReportVo> selectReportList(Page<Object> build, @Param("eid")Long eid,@Param("uname") String name,@Param("deptName") String deptName,@Param("uid")Long uid);

    List<TrainExamReportVo> getReportList(@Param("eid")Long eid, @Param("uname") String name, @Param("deptName") String deptName, @Param("uid")Long uid);
    Page<TrainExamReportVo> selectReportRank(Page<Object> build, @Param("eid")Long eid,@Param("uname") String name,@Param("deptName") String deptName,@Param("uid")Long uid);

}
