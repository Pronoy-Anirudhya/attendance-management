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
@Table(name = "MDG_COMPANY")
public class Company extends StandardTenantEntity {

    @Column(name = "COMP_ID")
    private String compId;

    @Column(name = "NAME")
    private String name;

    @Column(name = "ADDRESS")
    private String address;

    @JoinColumn(name = "HOLIDAY_CALENDAR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private HolidayCalendar holidayCalendar;

    // Stubbing other relationships as IDs to avoid deep graph
    @Column(name = "COUNTRY_ID")
    private String countryId; // Assuming UUID but using String loosely or verify UUID match
}
