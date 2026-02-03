package com.bracits.payrollmybrac.dto;

import java.time.LocalDate;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamCalendarSummaryDto {
    private Integer totalMembers;
    private Map<String, DailyTeamStats> dailyStats; // Key is ISO date string
}
