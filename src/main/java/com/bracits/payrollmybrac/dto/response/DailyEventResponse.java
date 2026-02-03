package com.bracits.payrollmybrac.dto.response;

import java.time.LocalDate;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DailyEventResponse {
    private LocalDate date;
    private String dayName;
    private String status; // "Present", "Absent", "Leave", "Holiday", "Weekend"
    private boolean isAbsent;
    private boolean isOnLeave;
    private boolean isHoliday;
    private boolean isWeekend;
    private boolean isPresent;
    private boolean isLate;
    private String leaveType;
    private String eventColor;
}
