package com.bracits.payrollmybrac.dto.response;

import java.time.LocalDate;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TeamDailySummaryResponse {
    private LocalDate date;
    private Long totalPresent;
    private Long totalAbsent;
    private Long totalOnLeave;
    private Long totalLate;
    private Long totalHoliday;
}
