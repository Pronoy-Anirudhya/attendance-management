package com.bracits.payrollmybrac.service;

import com.bracits.payrollmybrac.dto.response.CompLeaveBalanceResponse;
import com.bracits.payrollmybrac.dto.response.CompLeaveDetailResponse;
import com.bracits.payrollmybrac.dto.response.LeaveBalanceResponse;
import com.bracits.payrollmybrac.entity.CompLeaveLog;
import com.bracits.payrollmybrac.entity.LeaveBalance;
import com.bracits.payrollmybrac.repository.CompLeaveLogRepository;
import com.bracits.payrollmybrac.repository.LeaveBalanceRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LeaveBalanceService {

        private final LeaveBalanceRepository leaveBalanceRepository;
        private final CompLeaveLogRepository compLeaveLogRepository;

        @Transactional(readOnly = true)
        public CompLeaveBalanceResponse getCompensatoryLeaveBalance(UUID employeeId, Pageable pageable) {
                // Calculate total balance (sum of all active logs) independent of pagination
                // Assuming 1 log = 1 day logic for now as per previous assumption
                List<CompLeaveLog> allActiveLogs = compLeaveLogRepository.findActiveByEmployeeId(employeeId,
                                LocalDate.now());
                double totalBalance = allActiveLogs.size() * 1.0;

                // Fetch paginated details
                Page<CompLeaveLog> pagedLogs = compLeaveLogRepository.findActiveByEmployeeId(employeeId,
                                LocalDate.now(), pageable);

                // Transform to DTO Page
                Page<CompLeaveDetailResponse> detailsPage = pagedLogs.map(log -> CompLeaveDetailResponse.builder()
                                .id(log.getId())
                                .attendanceDate(log.getAttenDate())
                                .expiryDate(log.getExpiryDate())
                                .earned(1.0)
                                .used(0.0)
                                .balance(1.0)
                                .build());

                return CompLeaveBalanceResponse.builder()
                                .totalBalance(totalBalance)
                                .details(detailsPage)
                                .build();
        }

        @Transactional(readOnly = true)
        public List<LeaveBalanceResponse> getLeaveBalances() {
                return leaveBalanceRepository.findAll().stream()
                                .map(this::mapToResponse)
                                .collect(Collectors.toList());
        }

        @Transactional(readOnly = true)
        public List<LeaveBalanceResponse> getLeaveBalancesByEmployee(UUID employeeId) {
                return leaveBalanceRepository.findAll().stream()
                                .filter(lb -> lb.getEmployeeProfile() != null
                                                && lb.getEmployeeProfile().getId().equals(employeeId))
                                .map(this::mapToResponse)
                                .collect(Collectors.toList());
        }

        private LeaveBalanceResponse mapToResponse(LeaveBalance balance) {
                return LeaveBalanceResponse.builder()
                                .id(balance.getId())
                                .leaveTypeName(balance.getLeaveType() != null ? balance.getLeaveType().getName()
                                                : "Unknown")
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
