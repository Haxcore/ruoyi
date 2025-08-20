package com.supcon.web.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.supcon.common.core.config.AppConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页
 *
 * @author Lion Li
 */
@SaIgnore
@RequiredArgsConstructor
@RestController
public class IndexController {

    /**
     * 系统基础配置
     */
    private final AppConfig appConfig;

    /**
     * 访问首页，提示语
     */
    @GetMapping("/")
    public String index() {
        return "";
    }
}
