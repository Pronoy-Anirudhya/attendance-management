package com.bracits.payrollmybrac.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HR_LEAVE_APPLICATION")
public class LeaveApplication extends StandardTenantEntity {

    @Column(name = "APP_NUMBER")
    private String appNumber;

    @JoinColumn(name = "EMPLOYEE_PROFILE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private EmployeeProfile employeeProfile;

    @Column(name = "TRAN_TYPE")
    private Integer tranType;

    @JoinColumn(name = "LEAVE_APP_REVERSED_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private LeaveApplication leaveAppReversed;

    @Column(name = "APPLICATION_DATE")
    private LocalDate applicationDate;

    @JoinColumn(name = "LEAVE_PROFILE_LINE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private LeaveProfileLine leaveProfileLine;

    @Column(name = "START_DATE")
    private LocalDate startDate;

    @Column(name = "END_DATE")
    private LocalDate endDate;

    @Column(name = "DURATION_TYPE")
    private Integer durationType; // Enum ID

    @Column(name = "BALANCE_DAYS")
    private Double balanceDays;

    @Column(name = "TOTAL_DAYS")
    private Double totalDays;

    @Column(name = "WORKING_DAYS")
    private Double workingDays;

    @Column(name = "CALENDAR_DAYS")
    private Double calendarDays;

    @Column(name = "LEAVE_USED")
    private Boolean leaveUsed;

    @Column(name = "EXCEEDS_LEAVE_ENTITLEMENT")
    private Boolean exceedsLeaveEntitlement;

    @Column(name = "PROCESS_STATE")
    private Integer processState; // Enum ID

    @Column(name = "APPROVER_USERNAME")
    private String approverUsername;

    @Column(name = "APPROVER_DATE")
    private LocalDateTime approverDate;

    @Column(name = "NOTE", length = 500)
    private String note;

    @Column(name = "RECALL_DATE")
    private LocalDate recallDate;

    @JoinColumn(name = "REFERENCE_APPLICATION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private LeaveApplication referenceApplication;

    @OneToMany(mappedBy = "leaveApplication", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LeaveApplicationLine> leaveApplicationLine;

    @OneToMany(mappedBy = "leaveApplication", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LeaveApplicationDoc> leaveApplicationDoc;
}
