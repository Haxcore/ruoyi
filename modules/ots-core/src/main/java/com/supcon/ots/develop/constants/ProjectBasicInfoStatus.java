package com.supcon.ots.develop.constants;

/**
 * 项目基础信息状态 0 待开发 1项目大纲开发中 2项目大纲待审批 3项目大纲待修改 4待实施
 */
public interface ProjectBasicInfoStatus {

    /**
     * 待开发
     */
    String TO_BE_DEVELOPED = "0";

    /**
     * 开发中
     */
    String OUTLINE_DEVELOPING = "1";

    /**
     * 项目大纲待审核
     */
    String OUTLINE_TO_BE_APPROVAL = "2";

    /**
     * 项目大纲待修改
     */
    String OUTLINE_TO_BE_MODIFY = "3";

    /**
     * 课程大纲待开发
     */
    String COURSE_OUTLINE_TO_BE_DEVELOPED = "4";

    /**
     * 待实施
     */
    String OUTLINE_TO_BE_IMPLEMENT = "6";

    /**
     * 待归档
     */
    String PROJECT_TO_BE_ARCHIVE = "9";

    /**
     * 已归档
     */
    String PROJECT_ARCHIVED = "a";
}
