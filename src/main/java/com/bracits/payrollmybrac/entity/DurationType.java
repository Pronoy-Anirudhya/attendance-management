package com.bracits.payrollmybrac.entity;

import lombok.Getter;

@Getter
public enum DurationType {
    FULL_DAY(10),
    AM_FIRST_HALF_DAY(20),
    PM_SECOND_HALF_DAY(30);

    private final Integer id;

    DurationType(Integer id) {
        this.id = id;
    }

    public static DurationType fromId(Integer id) {
        for (DurationType dt : DurationType.values()) {
            if (dt.getId().equals(id)) {
                return dt;
            }
        }
        return null;
    }
}
