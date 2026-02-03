package com.bracits.payrollmybrac.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalendarDayDto {
    private LocalDate date;
    private String dayName;
    private String status; // Dictionary/Enum value
    private String eventTitle;
    private String colorCode;
}
