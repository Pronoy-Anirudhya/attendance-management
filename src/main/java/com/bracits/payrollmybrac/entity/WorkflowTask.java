package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "MDG_WORKFLOW_TASK")
public class WorkflowTask extends StandardTenantEntity {

    @Column(name = "DOC_NUMBER")
    private String docNumber;

    @Column(name = "ENTITY_ID")
    private UUID entityId;

    @Column(name = "ENTITY_NAME")
    private String entityName;

    @Column(name = "WF_CATEGORY")
    private Integer wfCategory; // Enum ID

    @Column(name = "WORKFLOW_DATE")
    private LocalDateTime workflowDate;

    @Column(name = "WORKFLOW_COMPLETE_DATE")
    private LocalDateTime workflowCompleteDate;

    @Column(name = "WORKFLOW_STATUS")
    private Integer workflowStatus; // Enum ID

    @JoinColumn(name = "EMPL_PROFILE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private EmplProfile emplProfile;

    @Lob
    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "INITIATED_BY_USER_NAME")
    private String initiatedByUserName;

    @Column(name = "TRAN_TYPE")
    private Integer tranType;
}
