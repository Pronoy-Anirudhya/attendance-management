package com.bracits.payrollmybrac.entity;

public enum HolidayType {
    REGULAR(10),
    OPTIONAL(20);

    private final Integer id;

    HolidayType(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public static HolidayType fromId(Integer id) {
        for (HolidayType at : HolidayType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null; // or default
    }
}
