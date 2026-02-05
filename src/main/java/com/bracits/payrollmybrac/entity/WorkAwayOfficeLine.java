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
@Table(name = "HR_WORK_AWAY_OFFICE_LINE")
// @org.hibernate.annotations.SQLRestriction("DELETE_TS IS NULL")
public class WorkAwayOfficeLine extends StandardTenantEntity {

    @Column(name = "ATTEND_DATE")
    private LocalDate attendDate;

    @Column(name = "WORKING_DAY")
    private Double workingDay;

    @Column(name = "VISIT_LOCATION")
    private String visitLocation;

    @Column(name = "WEEKEND_OR_HOLIDAY")
    private Boolean weekendOrHoliday;

    @JoinColumn(name = "WORK_AWAY_OFFICE_ID", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private WorkAwayOffice workAwayOffice;
}
