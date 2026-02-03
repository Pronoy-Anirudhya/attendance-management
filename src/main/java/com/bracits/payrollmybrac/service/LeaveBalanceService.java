package com.bracits.payrollmybrac.service;

import com.bracits.payrollmybrac.dto.response.LeaveBalanceResponse;
import com.bracits.payrollmybrac.entity.LeaveBalance;
import com.bracits.payrollmybrac.repository.LeaveBalanceRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LeaveBalanceService {

    private final LeaveBalanceRepository leaveBalanceRepository;

    @Transactional(readOnly = true)
    public List<LeaveBalanceResponse> getLeaveBalances() {
        // In a real scenario, this would filter by employee and leave year
        return leaveBalanceRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private LeaveBalanceResponse mapToResponse(LeaveBalance balance) {
        return LeaveBalanceResponse.builder()
                .id(balance.getId())
                .leaveTypeName(balance.getLeaveType() != null ? balance.getLeaveType().getName() : "Unknown")
                .entitled(balance.getEntitled())
                .opening(balance.getOpening())
                .adjustment(balance.getAdjustment())
                .inProcess(balance.getInprocessDays())
                .lateDeduct(balance.getLateDeductDays())
                .absentDeduct(balance.getAbsentDeductDays())
                .workAdj(balance.getWorkDaysLeaveAdj())
                .balance(balance.getBalanceDays())
                .build();
    }
}
