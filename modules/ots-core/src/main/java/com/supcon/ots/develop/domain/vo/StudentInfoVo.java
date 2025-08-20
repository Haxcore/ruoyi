package com.supcon.ots.develop.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class StudentInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 部门名
     */
    private String deptName;

    /**
     * 用户姓名
     */
    private String nickName;

    /**
     * 用户工号
     */
    private String userName;

}
