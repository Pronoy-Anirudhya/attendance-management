package com.bracits.payrollmybrac.entity;

import lombok.Getter;

@Getter
public enum ProcessState {
    DRAFT(1),
    NOT_STARTED(10),
    APPROVAL_IN_PROGRESS(20),
    RETURNED_FOR_CORRECTION(30),
    RECALLED_FOR_CORRECTION(35),
    CANCELLED(40),
    REJECTED(50),
    APPROVED(60);

    private final Integer id;

    ProcessState(Integer id) {
        this.id = id;
    }

    public static ProcessState fromId(Integer id) {
        for (ProcessState ps : ProcessState.values()) {
            if (ps.getId().equals(id)) {
                return ps;
            }
        }
        return null;
    }
}
