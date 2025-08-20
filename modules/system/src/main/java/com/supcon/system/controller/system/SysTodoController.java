package com.supcon.system.controller.system;

import com.supcon.common.core.domain.R;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.web.core.BaseController;
import com.supcon.system.domain.bo.SysTodoBo;
import com.supcon.system.domain.vo.SysTodoVo;
import com.supcon.system.service.ISysTodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 待办信息
 *
 * @author 张卫东
 * @date 2024-05-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/todo")
public class SysTodoController extends BaseController {

    private final ISysTodoService todoService;

    /**
     * 根据待办类型查询当前用户待办信息
     */
    @GetMapping("/listByType/{todoType}")
    public R<List<SysTodoVo>> queryList(@PathVariable String todoType) {
        return R.ok(todoService.queryListByType(todoType));
    }

    /**
     * 查询待办统计信息 当日 近1周 近1月 总共
     */
    @GetMapping("/todoStatistics")
    public R<Map<String, Integer>> queryTodoStatistics() {
        return R.ok(todoService.queryTodoStatistics());
    }

    /**
     * 根据时间段获取待办列表
     * @param period toady week month total
     */
    @GetMapping("/list/{period}")
    public TableDataInfo<SysTodoVo> listByPeriod(@PathVariable String period, PageQuery pageQuery) {
        return todoService.queryPageListByPeriod(period, pageQuery);
    }

    /**
     * 修改待办路由
     * @param bo
     */
    @PutMapping("/updateRouter")
    public R<Void> updateRouter(@RequestBody SysTodoBo bo) {
        return toAjax(todoService.updateRouter(bo));
    }

    /**
     * 查询待办名与路由
     */
    @GetMapping("/listRouter")
    public TableDataInfo<SysTodoVo> listRouter(String todoName, PageQuery pageQuery) {
        return todoService.queryPageListByTodoName(todoName, pageQuery);
    }
}
