package com.bracits.payrollmybrac.dto.response;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LeaveBalanceResponse {
    private UUID id;
    private String leaveTypeName;
    private Double entitled;
    private Double opening;
    private Double adjustment;
    private Double inProcess;
    private Double lateDeduct;
    private Double absentDeduct;
    private Double workAdj;
    private Double balance;
}
