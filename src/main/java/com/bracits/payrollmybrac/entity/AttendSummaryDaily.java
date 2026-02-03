package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HR_ATTEND_SUMMARY_DAILY")
public class AttendSummaryDaily extends StandardTenantEntity {

    @JoinColumn(name = "EMPLOYEE_PROFILE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private EmployeeProfile employeeProfile;

    @Column(name = "ATTEN_DATE")
    private LocalDate attenDate;

    @Column(name = "ENTRY_TIME")
    private LocalTime entryTime;

    @Column(name = "EXIT_TIME")
    private LocalTime exitTime;

    @Column(name = "LATE_IN")
    private Boolean lateIn;

    @Column(name = "ABSENT")
    private Boolean absent;

    @Column(name = "ON_LEAVE")
    private Boolean onLeave;

    @Column(name = "HOLIDAY")
    private Boolean holiday;

    @Column(name = "WEEKEND")
    private Boolean weekend;

    @Column(name = "PRESENT")
    private Boolean present;

    @Column(name = "ATTENDANCE_DAY_TYPE")
    private Integer attendanceDayType; // Enum ID

    @Column(name = "WORK_AWAY_TYPE")
    private Integer workAwayType; // Enum ID

    @Column(name = "LATEIN_MINUTE")
    private Integer lateInMinute;

    @Column(name = "EARLYOUT_MINUTE")
    private Integer earlyOutMinute;

    @Column(name = "OT_MINUTE")
    private Integer otMinute;

    @Column(name = "GROSS_MINUTE")
    private Integer grossMinute;

    @JoinColumn(name = "WORK_SHIFT_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private WorkShift workShift;

    @JoinColumn(name = "COMPANY_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Company company;
}
