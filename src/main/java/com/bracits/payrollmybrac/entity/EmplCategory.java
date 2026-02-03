package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HMD_EMPL_CATEGORY")
public class EmplCategory extends StandardTenantEntity {

    @Column(name = "EMPL_CATEGORY_CODE", unique = true)
    private String emplCategoryCode;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "PROB_PERIOD_PERM_EMPL")
    private Double probPeriodPermEmpl;

    // Stub for WorkflowGroup if needed later
    // private WorkflowGroup workflowGroup;

    @Column(name = "EMPL_TYPE")
    private Integer emplType;

    @Column(name = "USE_GRADE_GROUP")
    private Boolean useGradeGroup;

    @Column(name = "INACTIVE")
    private Boolean inactive;
}
