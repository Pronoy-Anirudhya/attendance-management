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
@Table(name = "HMD_LEAVE_PROFILE_LINE_LIMIT")
public class LeaveProfileLineLimit extends StandardTenantEntity {

    @Column(name = "LINE_NUMBER")
    private Integer lineNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EMPL_CATEGORY_ID")
    private EmplCategory emplCategory;

    @Column(name = "YEARS_OF_SERVICE")
    private Double yearsOfService;

    @Column(name = "LEAVE_DAYS_ENTITLED")
    private Double leaveDaysEntitled;

    @Column(name = "FOR_YEARS_OF_SERVICE_SLAB")
    private Boolean forYearsOfServiceSlab;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "LEAVE_PROFILE_LINE_ID", nullable = false)
    private LeaveProfileLine leaveProfileLine;
}
