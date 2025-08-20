package com.supcon.ots.plan.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApprovalType {
    AGREE(1, "同意"), REFUSE(2, "拒绝");

    private final int value;
    private final String desc;
}
