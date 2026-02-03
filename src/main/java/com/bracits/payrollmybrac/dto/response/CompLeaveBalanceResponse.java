package com.bracits.payrollmybrac.dto.response;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.domain.Page;

@Data
@Builder
public class CompLeaveBalanceResponse {
    private Double totalBalance;
    private Page<CompLeaveDetailResponse> details;
}
