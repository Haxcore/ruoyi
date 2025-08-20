package com.supcon.system.service;

import com.supcon.common.mybatis.core.page.PageQuery;
import com.supcon.common.mybatis.core.page.TableDataInfo;
import com.supcon.system.domain.bo.SysTodoBo;
import com.supcon.system.domain.vo.SysTodoVo;

import java.util.List;
import java.util.Map;

/**
 * 待办信息Service接口
 *
 * @author 张卫东
 * @date 2024-05-30
 */
public interface ISysTodoService {

    /**
     * 根据待办类型查询当前用户待办信息
     * @param todoType
     * @return
     */
    List<SysTodoVo> queryListByType(String todoType);

    /**
     * 统计当前用户待办信息数量
     * @return
     */
    Map<String, Integer> queryTodoStatistics();

    /**
     * 根据时间段获取待办列表
     * @param period toady week month total
     */
    TableDataInfo<SysTodoVo> queryPageListByPeriod(String period, PageQuery pageQuery);

    /**
     * 修改待办路由
     * @param bo
     * @return
     */
    int updateRouter(SysTodoBo bo);

    /**
     * 根据待办名称查询待办信息
     * @param todoName
     * @param pageQuery
     * @return
     */
    TableDataInfo<SysTodoVo> queryPageListByTodoName(String todoName, PageQuery pageQuery);
}
