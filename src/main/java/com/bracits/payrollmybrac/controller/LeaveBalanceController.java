package com.bracits.payrollmybrac.controller;

import com.bracits.payrollmybrac.dto.ApiResponse;
import com.bracits.payrollmybrac.dto.response.CompLeaveBalanceResponse;
import com.bracits.payrollmybrac.dto.response.LeaveBalanceResponse;
import com.bracits.payrollmybrac.service.LeaveBalanceService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/leave/balances")
@RequiredArgsConstructor
public class LeaveBalanceController {

    private final LeaveBalanceService leaveBalanceService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<LeaveBalanceResponse>>> getBalances() {
        return ResponseEntity.ok(ApiResponse.success(leaveBalanceService.getLeaveBalances()));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<ApiResponse<List<LeaveBalanceResponse>>> getBalancesByEmployee(
            @PathVariable UUID employeeId) {
        return ResponseEntity.ok(ApiResponse.success(leaveBalanceService.getLeaveBalancesByEmployee(employeeId)));
    }

    @GetMapping("/compensatory-balances/employee/{employeeId}")
    public ResponseEntity<ApiResponse<CompLeaveBalanceResponse>> getCompensatoryBalances(
            @PathVariable UUID employeeId, Pageable pageable) {
        return ResponseEntity
                .ok(ApiResponse.success(leaveBalanceService.getCompensatoryLeaveBalance(employeeId, pageable)));
    }
}
