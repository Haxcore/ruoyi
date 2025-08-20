package com.supcon.common.excel.core;

import com.alibaba.excel.write.style.row.AbstractRowHeightStyleStrategy;
import org.apache.poi.ss.usermodel.Row;

public class CustomRowHeightStyleStrategy extends AbstractRowHeightStyleStrategy {

    @Override
    protected void setHeadColumnHeight(Row row, int i) {

    }

    @Override
    protected void setContentColumnHeight(Row row, int i) {
        row.setHeight((short) 100); // 让Excel自动计算高度
    }
}
