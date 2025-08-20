package com.supcon.system.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supcon.common.core.utils.DateUtils;
import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.common.satoken.utils.LoginHelper;
import com.supcon.system.domain.SysTodo;
import com.supcon.system.domain.bo.SysTodoBo;
import com.supcon.system.domain.vo.SysTodoVo;
import com.supcon.system.mapper.SysTodoMapper;
import com.supcon.system.service.ISysTodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 待办信息Service业务层处理
 *
 * @author 张卫东
 * @date 2024-05-30
 */
@RequiredArgsConstructor
@Service
public class SysTodoServiceImpl implements ISysTodoService {

    private final SysTodoMapper baseMapper;


    /**
     * 根据待办类型查询当前用户待办信息
     *
     * @param todoType
     * @return
     */
    @Override
    public List<SysTodoVo> queryListByType(String todoType) {
        LambdaQueryWrapper<SysTodo> lqw = Wrappers.<SysTodo>lambdaQuery()
            .eq(SysTodo::getUserId, LoginHelper.getUserId());
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 统计当前用户待办信息数量 当日 近1周 近1月 总共
     *
     * @return
     */
    @Override
    public Map<String, Integer> queryTodoStatistics() {
        LambdaQueryWrapper<SysTodo> lqw = Wrappers.<SysTodo>lambdaQuery()
            .eq(SysTodo::getUserId, LoginHelper.getUserId());
        List<SysTodoVo> sysTodoVos = baseMapper.selectVoList(lqw);
        Map<String, Integer> result = new HashMap<>();
        result.put("today", (int) sysTodoVos.stream().filter(sysTodoVo -> DateUtils.isSameDay(new Date(), sysTodoVo.getCreateTime())).count());
        result.put("week", (int) sysTodoVos.stream().filter(sysTodoVo -> LocalDateTimeUtil.of(sysTodoVo.getCreateTime()).isAfter(LocalDateTime.now().plusDays(-7L))).count());
        result.put("month", (int) sysTodoVos.stream().filter(sysTodoVo -> LocalDateTimeUtil.of(sysTodoVo.getCreateTime()).isAfter(LocalDateTime.now().plusMonths(-30L))).count());
        result.put("total", sysTodoVos.size());
        return result;
    }

    /**
     * 根据时间段获取待办列表
     *
     * @param period    toady week month total
     * @param pageQuery
     */
    @Override
    public TableDataInfo<SysTodoVo> queryPageListByPeriod(String period, PageQuery pageQuery) {
        LambdaQueryWrapper<SysTodo> lqw = Wrappers.<SysTodo>lambdaQuery()
            .eq(SysTodo::getUserId, LoginHelper.getUserId());
        switch (period) {
            case "today":
                lqw.apply("date(create_time) = date(now())");
                break;
            case "week":
                lqw.apply("date(create_time) >= DATE_SUB(CURDATE(), INTERVAL 7 DAY)");
                break;
            case "month":
                lqw.apply("date(create_time) >= DATE_SUB(CURDATE(), INTERVAL 1 MONTH)");
                break;
            default:
                break;
        }
        Page<SysTodoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 更新路由
     * @param bo
     * @return
     */
    @Override
    public int updateRouter(SysTodoBo bo) {
        return baseMapper.update(null,
            Wrappers.<SysTodo>lambdaUpdate()
                .set(SysTodo::getRouter, bo.getRouter())
                .eq(SysTodo::getTodoName, bo.getTodoName())
        );
    }

    /**
     * 根据待办名称查询待办信息
     *
     * @param todoName
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<SysTodoVo> queryPageListByTodoName(String todoName, PageQuery pageQuery) {
        QueryWrapper<SysTodo> lqw = Wrappers.<SysTodo>query().select("distinct todo_name, router").like("todo_name", todoName);
        Page<SysTodoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
}
