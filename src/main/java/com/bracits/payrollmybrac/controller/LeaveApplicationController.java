package com.bracits.payrollmybrac.controller;

import com.bracits.payrollmybrac.dto.ApiResponse;
import com.bracits.payrollmybrac.dto.request.CreateLeaveApplicationRequest;
import com.bracits.payrollmybrac.dto.response.LeaveApplicationResponse;
import com.bracits.payrollmybrac.dto.response.RecallApplicationResponse;
import com.bracits.payrollmybrac.service.LeaveApplicationService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/leave/applications")
@RequiredArgsConstructor
public class LeaveApplicationController {

    private final LeaveApplicationService leaveApplicationService;

    @PostMapping
    public ResponseEntity<ApiResponse<LeaveApplicationResponse>> createApplication(
            @RequestBody CreateLeaveApplicationRequest request) {
        return ResponseEntity.ok(ApiResponse.success(leaveApplicationService.createLeaveApplication(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LeaveApplicationResponse>> getApplication(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(leaveApplicationService.getApplicationById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<LeaveApplicationResponse>>> getApplications(Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(leaveApplicationService.getApplications(pageable)));
    }

    @PostMapping("/{id}/recall")
    public ResponseEntity<ApiResponse<RecallApplicationResponse>> recallApplication(
            @PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(leaveApplicationService.recallApplication(id)));
    }
}
