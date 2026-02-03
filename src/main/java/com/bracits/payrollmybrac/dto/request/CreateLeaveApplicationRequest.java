package com.bracits.payrollmybrac.dto.request;

import com.bracits.payrollmybrac.entity.DurationType;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.Data;

@Data
public class CreateLeaveApplicationRequest {
    private UUID leaveTypeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private DurationType durationType;
    private String note;
    private Boolean saveAsDraft;
    private List<UUID> documentIds;

    // Additional fields for Accidental Leave
    private LocalDate eventDate;
    private LocalDate eventEndDate;
    private LocalDate hospitalAdmissionDate;
    private LocalDate hospitalDischargeDate;
    private LocalDate bedRestStartDate;
    private LocalDate bedRestEndDate;
    private String natureOfAccident;
}
