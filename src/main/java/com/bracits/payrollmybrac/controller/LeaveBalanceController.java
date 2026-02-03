package com.bracits.payrollmybrac.controller;

import com.bracits.payrollmybrac.dto.response.LeaveBalanceResponse;
import com.bracits.payrollmybrac.service.LeaveBalanceService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/leave/balances")
@RequiredArgsConstructor
public class LeaveBalanceController {

    private final LeaveBalanceService leaveBalanceService;

    @GetMapping
    public ResponseEntity<List<LeaveBalanceResponse>> getBalances() {
        return ResponseEntity.ok(leaveBalanceService.getLeaveBalances());
    }
}
