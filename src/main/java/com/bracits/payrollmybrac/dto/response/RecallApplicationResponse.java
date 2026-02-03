package com.bracits.payrollmybrac.dto.response;

import java.util.UUID;
import com.bracits.payrollmybrac.entity.ProcessState;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RecallApplicationResponse {
    private UUID id;
    private ProcessState processState;
    private String message;
}
