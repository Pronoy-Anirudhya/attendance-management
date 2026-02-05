package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.List;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.Date;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HR_WORK_AWAY_OFFICE")
// @org.hibernate.annotations.SQLRestriction("DELETE_TS IS NULL")
public class WorkAwayOffice extends StandardTenantEntity {

    @Column(name = "DOC_NO")
    private String docNo;

    @Column(name = "DOC_DATE")
    private LocalDate docDate;

    @JoinColumn(name = "EMPLOYEE_PROFILE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private EmployeeProfile employeeProfile;

    @JoinColumn(name = "COMPANY_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Company company;

    @JoinColumn(name = "LEAVE_YEAR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private LeaveYear leaveYear;

    @JoinColumn(name = "OPERATING_LOCATION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private OperatingLocation operatingLocation;

    @Column(name = "WORK_AWAY_TYPE")
    private Integer workAwayType; // Enum ID

    @Column(name = "DESTINATION_TYPE")
    private Integer destinationType; // Enum ID

    @Column(name = "WORK_ADDRESS")
    private String workAddress;

    @Column(name = "DELIVERABLES")
    private String deliverables;

    @Column(name = "PROCESS_STATE")
    private Integer processState; // Enum ID

    @Column(name = "TOTAL_DAYS")
    private Double totalDays;

    @Column(name = "RECALL_DATE")
    private LocalDate recallDate;

    @Column(name = "VISIT_START_TIME")
    private Date visitStartTime;

    @Column(name = "VISIT_END_TIME")
    private Date visitEndTime;

    @Column(name = "MIGRATED_APPL_HISTORY")
    private Boolean migratedApplHistory;

    @Column(name = "FILE_REF_ITINERARY", length = 1024)
    private String fileRefItinerary;

    @OneToMany(mappedBy = "workAwayOffice", fetch = FetchType.LAZY)
    private List<WorkAwayOfficeLine> workAwayOfficeLine;
}
