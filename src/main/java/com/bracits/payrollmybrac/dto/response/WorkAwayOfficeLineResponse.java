package com.bracits.payrollmybrac.dto.response;

import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class WorkAwayOfficeLineResponse {
    private UUID id;
    private LocalDate attendDate;
    private Double workingDay;
    private String visitLocation;
    private Boolean weekendOrHoliday;
}
