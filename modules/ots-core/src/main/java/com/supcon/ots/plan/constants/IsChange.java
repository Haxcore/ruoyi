package com.supcon.ots.plan.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum IsChange {
    UNCHANGE("0", "非变更"), CHANGE("1", "变更");

    private final String value;
    private final String desc;
}
