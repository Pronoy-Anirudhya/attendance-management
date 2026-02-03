package com.bracits.payrollmybrac.dto.response;

import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CompLeaveDetailResponse {
    private UUID id;
    private LocalDate attendanceDate;
    private LocalDate expiryDate;
    private Double earned;
    private Double used;
    private Double balance;
}
