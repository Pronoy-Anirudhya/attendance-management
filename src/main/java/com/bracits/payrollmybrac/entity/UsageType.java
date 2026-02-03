package com.bracits.payrollmybrac.entity;

import lombok.Getter;

@Getter
public enum UsageType {
    COMPENSATORY_LEAVE(10),
    OVERTIME(20);

    private final Integer id;

    UsageType(Integer id) {
        this.id = id;
    }

    public static UsageType fromId(Integer id) {
        for (UsageType type : UsageType.values()) {
            if (type.getId().equals(id)) {
                return type;
            }
        }
        return null;
    }
}
