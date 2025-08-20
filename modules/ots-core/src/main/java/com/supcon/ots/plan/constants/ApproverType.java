package com.supcon.ots.plan.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApproverType {
    PERSONNEL("1", "人员"), ROLE("2", "角色");

    private final String value;
    private final String desc;
}
