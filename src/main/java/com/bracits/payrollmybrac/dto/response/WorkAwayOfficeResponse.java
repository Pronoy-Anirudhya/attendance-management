package com.bracits.payrollmybrac.dto.response;

import lombok.Data;
import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Data
public class WorkAwayOfficeResponse {
    private UUID id;
    private String docNo;
    private LocalDate docDate;
    private Integer workAwayType;
    private String workAwayTypeName;
    private Integer destinationType;
    private Integer processState;
    private String processStateName;
    private String workAddress;
    private String deliverables;
    private Double totalDays;
    private LocalDate recallDate;
    private Date visitStartTime;
    private Date visitEndTime;
    private String createdBy; // requested by on UI usually matches createdBy
    private String operatingLocationName;
    private Boolean migratedApplHistory;
    private String fileRefItinerary;
    private java.util.List<WorkAwayOfficeLineResponse> lines;
}
