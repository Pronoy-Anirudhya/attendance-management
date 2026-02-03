package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "MDG_HOLIDAY")
public class Holiday extends StandardTenantEntity {

    @Column(name = "NAME")
    private String name;

    @Column(name = "DAY_")
    private Integer day;

    @Column(name = "MONTH_")
    private Integer month;

    @Column(name = "HOLIDAY_TYPE")
    private Integer holidayType; // Enum ID
}
