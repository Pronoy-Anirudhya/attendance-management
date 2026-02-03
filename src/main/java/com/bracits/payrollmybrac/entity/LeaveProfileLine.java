package com.bracits.payrollmybrac.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HMD_LEAVE_PROFILE_LINE")
public class LeaveProfileLine extends StandardTenantEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEAVE_TYPE_ID")
    private LeaveType leaveType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "LEAVE_PROFILE_ID", nullable = false)
    private LeaveProfile leaveProfile;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "LEAVE_ENTITLE_PERIOD")
    private Integer leaveEntitlePeriod;

    @Column(name = "NUMBER_OF_DAYS_PER_PERIOD")
    private Integer numberOfDaysPerPeriod;

    @Column(name = "LEAVE_WITHOUT_PAY")
    private Boolean leaveWithoutPay;

    @Column(name = "CAN_CARRY_FORWARD")
    private Boolean canCarryForward;

    @Column(name = "CARRY_FORWARD_LIMIT")
    private Double carryForwardLimit;

    @Column(name = "COUNT_HOLIDAY_WE_IN_RANGE")
    private Boolean countHolidayWeInRange;

    @Column(name = "NOTE_MANDATORY")
    private Boolean noteMandatory;

    @Column(name = "NOTE_MIN_LENGTH")
    private Long noteMinLength;

    @OneToMany(mappedBy = "leaveProfileLine", cascade = CascadeType.ALL)
    private List<LeaveProfileLineLimit> leaveProfileLineLimit;

    @OneToMany(mappedBy = "leaveProfileLine", cascade = CascadeType.ALL)
    private List<LeaveProfileLineElig> leaveProfileLineElig;
}
