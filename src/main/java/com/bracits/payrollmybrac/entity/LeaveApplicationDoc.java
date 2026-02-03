package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HR_LEAVE_APPLICATION_DOC")
public class LeaveApplicationDoc extends StandardTenantEntity {

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "FILE_REF", length = 1024)
    private String fileRef;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEAVE_APPLICATION_ID", nullable = false)
    private LeaveApplication leaveApplication;
}
