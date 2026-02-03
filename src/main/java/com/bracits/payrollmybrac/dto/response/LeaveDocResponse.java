package com.bracits.payrollmybrac.dto.response;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LeaveDocResponse {
    private UUID id;
    private String fileName;
    private String downloadUrl;
}
