package com.bracits.payrollmybrac.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyTeamStats {
    private int presentCount;
    private int absentCount;
    private int leaveCount;
    private int wfhCount;
}
