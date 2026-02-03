package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "MDG_EMPL_PROFILE")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
public class EmplProfile extends StandardTenantEntity {

    @Column(name = "EMPL_NUMBER")
    private String emplNumber;

    @Column(name = "EMPLOYEE_CODE")
    private String employeeCode;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "OFFICIAL_NAME") // 'NAME' in JMIX, renamed to avoid conflict or clarify
    private String name;

    @Column(name = "BIRTH_DATE")
    private LocalDate birthDate;

    @Column(name = "JOIN_DATE_ACTUAL")
    private LocalDate joinDateActual;

    @Column(name = "EMAIL_COMPANY")
    private String emailCompany;

    @Column(name = "EMAIL_PERSONAL")
    private String emailPersonal;

    @JoinColumn(name = "COMPANY_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Company company;

    @JoinColumn(name = "OPERATING_LOCATION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private OperatingLocation operatingLocation;

    @JoinColumn(name = "MANAGER_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private EmplProfile manager;

    // Stubbing other lookups as UUIDs to prevent graph explosion
    @Column(name = "DEPARTMENT_ID")
    private String departmentId;

    @Column(name = "DESIGNATION_ID")
    private String designationId;

    @Column(name = "JOB_POSITION_ID")
    private String jobPositionId;
}
