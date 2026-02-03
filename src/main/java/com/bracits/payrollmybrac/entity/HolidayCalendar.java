package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "MDG_HOLIDAY_CALENDAR")
public class HolidayCalendar extends StandardTenantEntity {

    @Column(name = "YEAR")
    private Integer year;

    @Column(name = "DESCRIPTION")
    private String description;

    // Omitting complex relationships for initial slice unless needed
}
