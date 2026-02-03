package com.bracits.payrollmybrac.entity;

public enum WorkAwayType {
    WORK_FROM_HOME(10),
    FIELD_VISIT(20),
    TOUR(30);

    private final Integer id;

    WorkAwayType(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public static WorkAwayType fromId(Integer id) {
        for (WorkAwayType wat : WorkAwayType.values()) {
            if (wat.getId().equals(id)) {
                return wat;
            }
        }
        return null;
    }
}
