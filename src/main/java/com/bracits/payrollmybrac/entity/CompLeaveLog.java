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
@Table(name = "HR_COMP_LEAVE_LOG")
public class CompLeaveLog extends StandardTenantEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EMPLOYEE_PROFILE_ID")
    private EmployeeProfile employeeProfile;

    @Column(name = "ATTEN_DATE")
    private LocalDate attenDate;

    @Column(name = "ATTEN_STATUS")
    private String attenStatus;

    @Column(name = "EXPIRY_DATE")
    private LocalDate expiryDate;

    @Column(name = "COMPEN_LEAVE_DATE")
    private LocalDate compenLeaveDate;

    @Column(name = "USAGE_TYPE")
    private Integer usageType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEAVE_APPLICATION_ID")
    private LeaveApplication leaveApplication;
}
