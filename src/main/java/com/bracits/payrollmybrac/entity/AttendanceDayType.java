package com.bracits.payrollmybrac.entity;

public enum AttendanceDayType {
    WORKING_DAY(10),
    WEEKEND(20),
    HOLIDAY(30);

    private final Integer id;

    AttendanceDayType(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public static AttendanceDayType fromId(Integer id) {
        for (AttendanceDayType at : AttendanceDayType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}
