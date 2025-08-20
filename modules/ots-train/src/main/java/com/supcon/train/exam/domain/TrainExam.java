package com.supcon.train.exam.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supcon.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "ots_train_exam")
public class TrainExam extends BaseEntity {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 考试名称
     */
    @TableField(value = "`name`")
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
     * 成绩发布时间
     */
    private Date scorePublishTime;
    /**
     * 考试试长
     */
    private Integer examTime;
    /**
     * 考试类别
     */
    private String examType;
    /**
     * 考试说明
     */
    private String examProfile;
    /**
     * 合格率
     */
    private int passRate;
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
     * 允许补考
     */
    private boolean allowFixed;
    /**
     * 补考次属
     */
    private int fixedCount;
    /**
     * 在线验证次属
     */
    private int checkOnlineCount;
    /**
     * 限制切换次属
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
    /**
     * 发布状态
     */
    private boolean publishState;

    private boolean hiddenName;

    /**
     * 课程下的考试任务
     */
    private String forCourse;
    /**
     * 自动阅卷
     */
    private Boolean autoReview;

    /**
     * 发布时间每次发布时更新
     */
    private Date publishTime;

    private Long practiceId;

    private Boolean shotPermission;
}
