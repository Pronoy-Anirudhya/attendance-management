package com.bracits.payrollmybrac.dto.response;

import java.time.LocalDate;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HolidayResponse {
    private LocalDate date;
    private String name;
    private String description;
}
