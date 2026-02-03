package com.bracits.payrollmybrac.dto.response;

import java.time.LocalDate;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LeaveLineResponse {
    private LocalDate date;
    private Double days;
}
