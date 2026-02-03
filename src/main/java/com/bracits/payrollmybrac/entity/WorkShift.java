package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "MDG_WORK_SHIFT")
public class WorkShift extends StandardTenantEntity {

    @Column(name = "SHIFT_CODE")
    private String shiftCode;

    @Column(name = "NAME")
    private String name;

    @Column(name = "ACTIVE_STATUS")
    private Integer activeStatus; // Map to Enum if needed

    @Column(name = "START_TIME")
    private LocalTime startTime;

    @Column(name = "FINISH_TIME")
    private LocalTime finishTime;

    @Column(name = "GROSS_HOURS")
    private Double grossHours;

    @Column(name = "NIGHT_SHIFT")
    private Boolean nightShift;

    @Column(name = "FLEXI_HOUR")
    private Boolean flexiHour;
}
