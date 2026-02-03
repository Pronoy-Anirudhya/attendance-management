package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.time.LocalDate;
import java.util.Date;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HR_ATTEND_SUMMARY_DAILY")
public class AttendSummaryDaily extends StandardTenantEntity {

    @JoinColumn(name = "COMPANY_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Company company;

    @JoinColumn(name = "OPERATING_LOCATION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private OperatingLocation operatingLocation;

    @JoinColumn(name = "EMPLOYEE_PROFILE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private EmployeeProfile employeeProfile;

    @Column(name = "ATTEN_DATE")
    @Temporal(TemporalType.DATE)
    private LocalDate attenDate;

    @Column(name = "DAY_NAME")
    private String dayName;

    @Column(name = "LATE_IN")
    private Boolean lateIn;

    @Column(name = "EARLY_OUT")
    private Boolean earlyOut;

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

    @Column(name = "LEAVE_DAY")
    private Double leaveDay;

    // Additional fields can be added if needed, but these are core for the API
}
