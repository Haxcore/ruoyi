package com.supcon.system.domain.bo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 待办信息业务对象 ots_todo
 *
 * @author 张卫东
 * @date 2024-05-30
 */
@Data
@EqualsAndHashCode
public class SysTodoBo {

    /**
     * 待办名称
     */
    @NotBlank(message = "待办名称不能为空")
    private String todoName;

    /**
     * 路由地址
     */
    @NotBlank(message = "路由地址不能为空")
    private String router;

}
