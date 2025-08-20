package com.supcon.common.excel.convert;

import cn.hutool.core.convert.Convert;
import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import java.util.List;

/**
 * 列表对象转换为Java字符串
 */
@Slf4j
public class ExcelListConvert implements Converter<List<?>> {

    @Override
    public List<?> convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws JsonProcessingException {

        String json = cellData.getStringValue();
        return new ObjectMapper().readValue(json, new TypeReference<>() {});
    }
    @Override
    public WriteCellData<String> convertToExcelData(List<?> list, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        if (list.isEmpty()) {
            return new WriteCellData<>("");
        }
        try {
            // 使用 ObjectMapper 将列表转换为 JSON 字符串
            String jsonString = new ObjectMapper().writeValueAsString(list);
            return new WriteCellData<>(jsonString);
        } catch (JsonProcessingException e) {
            // 处理异常，例如返回一个错误信息或记录日志
            e.printStackTrace();
            return new WriteCellData<>(""); // 或者根据需要返回一个默认值
        }
    }
}
