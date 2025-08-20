package com.supcon.ots.plan.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.supcon.common.core.domain.R;
import com.supcon.common.web.core.BaseController;
import com.supcon.ots.plan.domain.ChangeShifts;
import com.supcon.ots.plan.domain.vo.ChangeShiftsVo;
import com.supcon.ots.plan.mapper.ChangeShiftsMapper;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 倒班信息基础
 *
 * @author 张卫东
 * @date 2024-04-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ots/changeShifts")
public class ChangeShiftsController extends BaseController {

    private final ChangeShiftsMapper changeShiftsMapper;

    /**
     * 查询倒班信息基础列表
     */
    @GetMapping("{date}")
    public R<List<ChangeShiftsVo>> getByMonth(@PathVariable @Length(min = 6, max = 6, message = "日期格式为yyyyMM") String date) {
        List<ChangeShifts> changeShifts = changeShiftsMapper.selectList();
        DateTime begin = DateUtil.parse(date, "yyyyMM");
        int lastDayOfMonth = begin.getLastDayOfMonth();
        DateTime end = DateUtil.parse(date + lastDayOfMonth);
        List<DateTime> dateTimes = DateUtil.rangeToList(DateUtil.beginOfDay(begin), DateUtil.endOfDay(end), DateField.DAY_OF_YEAR);
        ArrayList<ChangeShiftsVo> changeShiftsVos = new ArrayList<>(dateTimes.size());
        long days = DateUtil.betweenDay(DateUtil.parse("2024-04-01"), dateTimes.get(0), true);
        for (int i = 0; i < dateTimes.size(); i++) {
            ChangeShiftsVo changeShiftsVo = new ChangeShiftsVo();
            BeanUtils.copyProperties(changeShifts.get((int) (days + i) % 24), changeShiftsVo);
            changeShiftsVo.setDate(dateTimes.get(i));
            changeShiftsVos.add(changeShiftsVo);
        }
        return R.ok(changeShiftsVos);
    }

    /**
     * 查询倒班信息基础列表
     */
    @SaIgnore
    @GetMapping("/byDay/{date}")
    public R<ChangeShiftsVo> getByDay(@PathVariable @Length(min = 8, max = 8, message = "日期格式为yyyyMMdd") String date) {
        List<ChangeShiftsVo> changeShifts = changeShiftsMapper.selectVoList();
        DateTime parse = DateUtil.parse(date, "yyyyMMdd");
        long betweenDay = DateUtil.betweenDay(DateUtil.parse("2024-04-01"), parse, true);
        return R.ok(changeShifts.get((int) betweenDay % 24));
    }
}

























