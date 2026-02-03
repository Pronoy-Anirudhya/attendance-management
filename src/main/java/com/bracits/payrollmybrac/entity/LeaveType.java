package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HMD_LEAVE_TYPE")
public class LeaveType extends StandardTenantEntity {

    @Column(name = "LEAVE_TYPE_CODE", unique = true, nullable = false)
    private String leaveTypeCode;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "COLOUR")
    private String colour;
}
