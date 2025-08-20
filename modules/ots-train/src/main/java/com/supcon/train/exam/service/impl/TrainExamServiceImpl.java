package com.supcon.train.exam.service.impl;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.domain.model.LoginUser;
import com.supcon.common.core.utils.MapstructUtils;
import com.supcon.common.core.utils.StringUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.redis.utils.RedisUtils;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.train.exam.domain.*;
import com.supcon.train.exam.domain.bo.TrainExamBo;
import com.supcon.train.exam.domain.vo.TrainExamReportVo;
import com.supcon.train.exam.domain.vo.TrainExamVo;
import com.supcon.train.exam.domain.vo.TrainPaperVo;
import com.supcon.train.exam.mapper.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.supcon.train.exam.service.ITrainExamService;

@Service
@RequiredArgsConstructor
public class TrainExamServiceImpl extends ServiceImpl<TrainExamMapper, TrainExam> implements ITrainExamService {

    private final TrainPaperExamMapper tpeMapper;
    private final TrainPaperMapper trainPaperMapper;
    private final TrainExamMapper trainExamMapper;
    private final TrainExamReportMapper trainExamReportMapper;
    private final TrainExamErrorMapper trainExamErrorMapper;
    private final TrainExamMemberMapper trainExamMemberMapper;
    private final TrainTeacherMapper trainTeacherMapper;

    @Override
    public TableDataInfo<TrainExamVo> queryPageList(TrainExamBo bo,PageQuery pageQuery) {

        LambdaQueryWrapper<TrainExam> lqw = buildQueryWrapper(bo);

        Page<TrainExamVo> result = trainExamMapper.selectVoPage(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    @Override
    public TrainExamBo add(TrainExamBo bo) {
        TrainExam add = MapstructUtils.convert(bo, TrainExam.class);
        //保存批阅人讲师表

        validEntityBeforeSave(add);
        boolean flag = baseMapper.insertOrUpdate(add);
        //更新考试内设置、批阅人、关联部门权限等
        if (flag && add!=null) {
            bo.setId(add.getId());
        }
        return bo;
    }
    public Boolean saveReviews(TrainExamBo bo){
        //更新考试内设置、批阅人、关联部门权限等
        trainTeacherMapper.delete(new LambdaQueryWrapper<TrainTeacher>()
            .eq(TrainTeacher::getId, bo.getId()));

        return trainTeacherMapper.insertBatch(bo.getReviewUsers());
    }
    @Override
    public Boolean update(TrainExamBo bo) {
        TrainExam update = MapstructUtils.convert(bo, TrainExam.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public boolean remove(List<Long> ids) {

        return baseMapper.deleteByIds(ids)>0;
    }

    @Override
    public boolean addPaper2Exam(long eid, long pid ,Long oid) {
        //判断是否存在历史并覆盖
        long count=tpeMapper.selectCount(new LambdaQueryWrapper<TrainPaperExam>().eq(TrainPaperExam::getExamId, eid));
        if(count>0){
            tpeMapper.delete(new LambdaQueryWrapper<TrainPaperExam>()
                .eq(TrainPaperExam::getExamId, eid)
                .eq(TrainPaperExam::getPaperId, oid));
        }
        TrainPaperExam trainPaperExam = new TrainPaperExam(eid,pid);

        return tpeMapper.insertOrUpdate(trainPaperExam);
    }

    @Override
    public List<TrainExamVo> selectMyExam(TrainExamBo vo) {
        Long userId = LoginHelper.getUserId();
        Long deptId = LoginHelper.getDeptId();
        if (LoginHelper.getLoginUser() == null || userId == null ||  deptId == null) {
            return new ArrayList<>();
        }
        return baseMapper.selectMyExamList(userId,deptId,vo.getPublishTime());
    }

    @Override
    public TrainExamVo getExamByPrimary(Long eid) {
        TrainExamVo vo=baseMapper.getExamInfo(eid);
        vo.setReviewUsers(trainTeacherMapper.selectTeacherList(eid));
        if(vo.getPracticeId()!=null){
            TrainPaperVo vo1 = trainPaperMapper.selectVoById(vo.getPracticeId());
            if(vo1!=null){
                vo.setPracticeName(vo1.getName());;
            }
        }
        return vo;
    }

    @Override
    public boolean publish(TrainExamBo bo) {
        TrainExam trainExam = baseMapper.selectById(bo.getId());
        trainExam.setPublishState(bo.getPublishState());
        trainExam.setPublishTime(new Date());
        return baseMapper.insertOrUpdate(trainExam);
    }

    @Override
    public boolean copy(TrainExamBo bo) {
        //TODO 复制考试
        //TODO 复制成员
        //TODO 复制试卷
        return false;
    }

    /**
     * 统计考试概况
     */
    @Override
    public JSONObject statistic(TrainExamBo bo) {
        //查询当前报告数量
        long count=trainExamReportMapper.selectCount(new LambdaQueryWrapper<TrainExamReport>().eq(TrainExamReport::getExamId, bo.getId()));
        //查询当前成员人数
        long userCount=trainExamMemberMapper.countMemberUser(bo.getId());
        //查询待批阅报告数量
        long waitReviewCount=trainExamReportMapper.selectCount(
            new LambdaQueryWrapper<TrainExamReport>()
                .eq(TrainExamReport::getExamId, bo.getId())
                .eq(TrainExamReport::getNeedReview, true));
        //异常数量
        long errorCount=trainExamErrorMapper.selectCount(
            new LambdaQueryWrapper<TrainExamError>()
                .eq(TrainExamError::isErrorRelease, false)
                .eq(TrainExamError::getExamId, bo.getId()));
        JSONObject json=new JSONObject();
        json.putOnce("reportCount",count);
        json.putOnce("userCount",userCount);
        json.putOnce("waitReviewCount",waitReviewCount);
        json.putOnce("errorCount",errorCount);
        return json;
    }

    private LambdaQueryWrapper<TrainExam> buildQueryWrapper(TrainExamBo bo) {
        Map<String,Object> params=bo.getParams();
        LambdaQueryWrapper<TrainExam> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, TrainExam::getForCourse, '0');
        lqw.like(StringUtils.isNotBlank(bo.getName()),TrainExam::getName,bo.getName());
        lqw.between(params.get("startTime") != null && params.get("endTime") != null,
            TrainExam::getCreateTime, params.get("startTime"), params.get("endTime"));
        lqw.eq(StringUtils.isNotBlank(bo.getExamType()),TrainExam::getExamType,bo.getExamType());
        lqw.eq(bo.getPublishState()!=null,TrainExam::isPublishState,bo.getPublishState());
        lqw.orderByAsc(TrainExam::getId);
        return lqw;
    }
    private void validEntityBeforeSave(TrainExam entity) {
        //TODO 做一些数据校验,如唯一约束
    }
    private TrainExamReportVo preValid(TrainExamBo bo){
        //提前校验、是否存在异常
        LoginUser user = LoginHelper.getLoginUser();
        //查看是否存在缓存
        if (user != null) {
            return RedisUtils.getCacheObject((user.getUserId()+bo.getId().toString()));
        }
        return null;
    }
    public boolean fixedTimeCheck(TrainExamBo bo){
        // 从数据库中获取考试信息
        TrainExamVo vo = baseMapper.selectVoById(bo.getId());
        // 查询用户对指定考试的报告数量
        Long count = trainExamReportMapper.selectCount(
            new LambdaQueryWrapper<TrainExamReport>()
                .eq(TrainExamReport::getExamId, bo.getId())  // 按考试ID过滤
                .eq(TrainExamReport::getUserId, LoginHelper.getUserId()) // 按用户ID过滤
        );
        // 如果用户已有成绩记录
        if(count > 0){
            // 检查是否允许补考，并且补考次数是否小于已经记录的次数
            return vo.isAllowFixed() && vo.getFixedCount() > count;
        }
        // 如果用户没有记录，返回 true，表示允许进行补考操作
        return true;
    }
    @Override
    public boolean checkExamTime(TrainExamBo bo) {
        // 从数据库中获取考试时间信息
        TrainExamVo vo = baseMapper.selectVoById(bo.getId());

        // 获取考试的开始和结束时间
        Date startTime = vo.getStartTime();
        Date endTime = vo.getEndTime();

        // 如果开始时间或结束时间为空，返回 false
        if (startTime == null || endTime == null) {
            return true; // 时间参数略过
        }
        // 获取当前时间
        Date currentTime = new Date();
        // 判断当前时间是否在开始和结束时间之间
        return currentTime.after(startTime) && currentTime.before(endTime);
    }

    @Override
    public boolean checkExamPaper(TrainExamBo bo) {
        //查询是否配置试卷
        long count=tpeMapper.selectCount(new LambdaQueryWrapper<TrainPaperExam>().eq(TrainPaperExam::getExamId, bo.getId()));
        return count>0;
    }
}
