package com.supcon.common.translation.core.impl;

import com.supcon.common.core.service.OssService;
import com.supcon.common.translation.annotation.TranslationType;
import com.supcon.common.translation.constant.TransConstant;
import com.supcon.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@TranslationType(type = TransConstant.OSS_ID_TO_ORIGINAL_NAME)
public class OssOriginalNameTranslationImpl implements TranslationInterface<String> {
    private final OssService ossService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof Long id) {
            return ossService.selectOriginalNameById(id);
        }
        return null;
    }
}
