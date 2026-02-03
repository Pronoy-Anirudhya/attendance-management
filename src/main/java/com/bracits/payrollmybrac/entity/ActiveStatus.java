package com.bracits.payrollmybrac.entity;

public enum ActiveStatus {
    ACTIVE(10),
    INACTIVE(20);

    private final Integer id;

    ActiveStatus(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public static ActiveStatus fromId(Integer id) {
        for (ActiveStatus at : ActiveStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}
