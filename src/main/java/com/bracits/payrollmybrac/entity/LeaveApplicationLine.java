package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HR_LEAVE_APPLICATION_LINE")
public class LeaveApplicationLine extends StandardTenantEntity {

    @Column(name = "LEAVE_DATE", nullable = false)
    private LocalDate leaveDate;

    @JoinColumn(name = "LEAVE_PROFILE_LINE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private LeaveProfileLine leaveProfileLine;

    @Column(name = "LEAVE_DAY")
    private Double leaveDay;

    @JoinColumn(name = "LEAVE_YEAR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private LeaveYear leaveYear;

    @Column(name = "DURATION_TYPE")
    private Integer durationType;

    @Column(name = "PROCESSED")
    private Boolean processed;

    @Column(name = "REMARKS")
    private String remarks;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEAVE_APPLICATION_ID", nullable = false)
    private LeaveApplication leaveApplication;
}
