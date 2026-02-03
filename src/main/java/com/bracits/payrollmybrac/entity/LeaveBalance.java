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
@Table(name = "HR_LEAVE_BALANCE")
public class LeaveBalance extends StandardTenantEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EMPLOYEE_PROFILE_ID")
    private EmployeeProfile employeeProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEAVE_YEAR_ID")
    private LeaveYear leaveYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEAVE_PROFILE_LINE_ID")
    private LeaveProfileLine leaveProfileLine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEAVE_TYPE_ID")
    private LeaveType leaveType;

    @Column(name = "OPENING")
    private Double opening;

    @Column(name = "ENTITLED")
    private Double entitled;

    @Column(name = "ADJUSTMENT")
    private Double adjustment;

    @Column(name = "LEAVE_APPROVED")
    private Double leaveApproved;

    @Column(name = "INPROCESS_DAYS")
    private Double inprocessDays;

    @Column(name = "LATE_DEDUCT_DAYS")
    private Double lateDeductDays;

    @Column(name = "ABSENT_DEDUCT_DAYS")
    private Double absentDeductDays;

    @Column(name = "WORK_DAYS_LEAVE_ADJ")
    private Double workDaysLeaveAdj;

    @Column(name = "BALANCE_DAYS")
    private Double balanceDays;
}
