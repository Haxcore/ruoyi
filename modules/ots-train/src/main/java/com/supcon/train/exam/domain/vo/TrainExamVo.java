package com.supcon.train.exam.domain.vo;

import com.supcon.common.mybatis.core.domain.BaseEntity;
import com.supcon.train.exam.domain.TrainExam;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = TrainExam.class)
public class TrainExamVo extends BaseEntity {

    private Long id;
    /**
     * 考试名称
     */
    private String name;
    /**
     * 开始时间
     */
    private Date startTime;
    /**
     * 结束时间
     */
    private Date endTime;
    /**
     * 考试类别
     */
    private String examType;
    /**
     * 考试说明
     */
    private String examProfile;
    /**
     * 考试封面
     */
    private String fmURL;
    /**
     * 答题模式
     */
    private String questState;
    /**
     * 允许查看分数
     */
    private boolean checkScorePermission;
    /**
     * 允许查看答案
     */
    private boolean checkAnswerPermission;
    /**
     * 成绩发布时间
     */
    private Date scorePublishTime;
    /**
     * 考试试长
     */
    private Integer examTime;
    /**
     * 合格率
     */
    private int passRate;
    /**
     * 允许补考
     */
    private boolean allowFixed;
    /**
     * 补考次数
     */
    private int fixedCount;
    /**
     * 在线验证次数
     */
    private int checkOnlineCount;
    /**
     * 限制切换次数
     */
    private int limitCheckTime;
    /**
     * 试卷乱序设置
     */
    private boolean randomOrder;
    /**
     * 允许回头查看
     */
    private boolean checkBackPermission;
    /**
     * 考生在线验证
     */
    private boolean checkOnline;
    /**
     * 限制考试页面切换
     */
    private boolean limitPageChange;
    /**
     * 禁止复制、粘贴、剪切
     */
    private boolean limitClipboard;

    private boolean publishState;

    private Long pid;

    private List<TrainTeacherVo> reviewUsers;

    private boolean hiddenName;

    /**
     * 课程下的考试任务
     */
    private String forCourse;

    private String userName;

    private String paperName;

    private Boolean autoReview;

    private Long practiceId;

    private String practiceName;

    private Boolean shotPermission;
}
