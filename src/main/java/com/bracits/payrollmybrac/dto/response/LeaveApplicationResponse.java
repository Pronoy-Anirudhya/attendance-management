package com.bracits.payrollmybrac.dto.response;

import com.bracits.payrollmybrac.entity.ProcessState;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LeaveApplicationResponse {
    private UUID id;
    private String appNumber;
    private String leaveTypeName;
    private String colour;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double totalDays;
    private ProcessState status;
    private LocalDate appliedDate;
    private String note;
    private String supervisorNote;
    private List<LeaveLineResponse> lines;
    private List<LeaveDocResponse> documents;
    private Boolean canEdit;
    private Boolean canWithdraw;
    private Boolean canRecall;
}
