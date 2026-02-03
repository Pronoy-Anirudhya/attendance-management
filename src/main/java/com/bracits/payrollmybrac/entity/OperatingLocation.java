package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
// OperatingLocation in JMIX snippet did NOT extend StandardTenantEntity, it had
// explicit ID column
@Entity
@Table(name = "MDG_OPERATING_LOCATION")
public class OperatingLocation {

    @jakarta.persistence.Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    @Column(name = "OPER_LOC_CODE")
    private String operLocCode;

    @Column(name = "NAME")
    private String name;

    @Column(name = "ADDRESS")
    private String address;

    @JoinColumn(name = "HOLIDAY_CALENDAR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private HolidayCalendar holidayCalendar;

    @JoinColumn(name = "WORK_SHIFT_DEFAULT_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private WorkShift workShiftDefault;

    @JoinColumn(name = "PARENT_OPER_LOCATION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private OperatingLocation parentOperLocation;
}
