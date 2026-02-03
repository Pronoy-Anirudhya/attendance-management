package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "HR_EMPL_WORK_CALENDAR")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmplWorkCalendar extends StandardTenantEntity {

    @JoinColumn(name = "EMPLOYEE_PROFILE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private EmployeeProfile employeeProfile;

    @JoinColumn(name = "COMPANY_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Company company;

    @JoinColumn(name = "OPERATING_LOCATION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private OperatingLocation operatingLocation;

    @JoinColumn(name = "WORK_SHIFT_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private WorkShift workShift;

    // Stubbing RotateRule to avoid extra file for now, or map as ID if strict
    @Column(name = "WORK_SHIFT_ROTATE_RULE_ID")
    private java.util.UUID workShiftRotateRuleId;

    @Column(name = "DUTY_DATE")
    private java.time.LocalDate dutyDate;

    @Column(name = "ATTENDANCE_DAY_TYPE")
    private Integer attendanceDayType; // Enum ID

    @JoinColumn(name = "HOLIDAY_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Holiday holiday;

    @Column(name = "USER_EMPLOYEE_CODE")
    private String userEmployeeCode;
}
