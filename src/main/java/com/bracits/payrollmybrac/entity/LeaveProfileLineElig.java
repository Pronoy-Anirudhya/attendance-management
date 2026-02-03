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
@Table(name = "HMD_LEAVE_PROFILE_LINE_ELIG")
public class LeaveProfileLineElig extends StandardTenantEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EMPL_CATEGORY_ID")
    private EmplCategory emplCategory;

    @Column(name = "MIN_CONTRACT_MONTHS")
    private Double minContractMonths;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "LEAVE_PROFILE_LINE_ID", nullable = false)
    private LeaveProfileLine leaveProfileLine;
}
