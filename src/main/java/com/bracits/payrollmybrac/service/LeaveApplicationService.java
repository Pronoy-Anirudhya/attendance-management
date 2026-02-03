package com.bracits.payrollmybrac.service;

import com.bracits.payrollmybrac.dto.request.CreateLeaveApplicationRequest;
import com.bracits.payrollmybrac.dto.response.LeaveApplicationResponse;
import com.bracits.payrollmybrac.dto.response.LeaveLineResponse;
import com.bracits.payrollmybrac.dto.response.RecallApplicationResponse;
import com.bracits.payrollmybrac.entity.DurationType;
import com.bracits.payrollmybrac.entity.LeaveApplication;
import com.bracits.payrollmybrac.entity.LeaveApplicationLine;
import com.bracits.payrollmybrac.entity.ProcessState;
import com.bracits.payrollmybrac.repository.LeaveApplicationRepository;
import com.bracits.payrollmybrac.repository.LeaveTypeRepository;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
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
public class LeaveApplicationService {

    private final LeaveApplicationRepository leaveApplicationRepository;
    private final LeaveTypeRepository leaveTypeRepository;

    @Transactional
    public LeaveApplicationResponse createLeaveApplication(CreateLeaveApplicationRequest request) {
        LeaveApplication application = new LeaveApplication();
        application.setId(UUID.randomUUID());
        application.setAppNumber("LA-" + System.currentTimeMillis()); // Pseudo-generator
        application.setStartDate(request.getStartDate());
        application.setEndDate(request.getEndDate());
        application.setDurationType(request.getDurationType().getId());
        application.setNote(request.getNote());

        ProcessState state = Boolean.TRUE.equals(request.getSaveAsDraft()) ? ProcessState.DRAFT
                : ProcessState.APPROVAL_IN_PROGRESS;
        application.setProcessState(state.getId());
        application.setApplicationDate(LocalDate.now());

        // Calculate total days (simplified logic)
        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;
        double totalDays = (double) days;
        if (request.getDurationType() != DurationType.FULL_DAY) {
            totalDays = totalDays * 0.5;
        }
        application.setTotalDays(totalDays);

        // Populate lines
        List<LeaveApplicationLine> lines = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            LeaveApplicationLine line = new LeaveApplicationLine();
            line.setId(UUID.randomUUID());
            line.setLeaveDate(request.getStartDate().plusDays(i));
            line.setLeaveDay(
                    request.getDurationType() == DurationType.FULL_DAY ? 1.0 : 0.5);
            line.setDurationType(request.getDurationType().getId());
            line.setLeaveApplication(application);
            lines.add(line);
        }
        application.setLeaveApplicationLine(lines);

        LeaveApplication saved = leaveApplicationRepository.save(application);

        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public LeaveApplicationResponse getApplicationById(UUID id) {
        LeaveApplication application = leaveApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave application not found"));
        return mapToResponse(application);
    }

    @Transactional(readOnly = true)
    public Page<LeaveApplicationResponse> getApplications(Pageable pageable) {
        return leaveApplicationRepository.findAll(pageable).map(this::mapToResponse);
    }

    private LeaveApplicationResponse mapToResponse(LeaveApplication application) {
        return LeaveApplicationResponse.builder()
                .id(application.getId())
                .appNumber(application.getAppNumber())
                .startDate(application.getStartDate())
                .endDate(application.getEndDate())
                .totalDays(application.getTotalDays())
                .status(ProcessState.fromId(application.getProcessState()))
                .appliedDate(application.getApplicationDate())
                .note(application.getNote())
                .lines(application.getLeaveApplicationLine() != null ? application.getLeaveApplicationLine().stream()
                        .map(line -> LeaveLineResponse.builder()
                                .date(line.getLeaveDate())
                                .days(line.getLeaveDay())
                                .build())
                        .collect(Collectors.toList()) : new ArrayList<>())
                .canEdit(application.getProcessState().equals(ProcessState.DRAFT.getId()) ||
                        application.getProcessState().equals(ProcessState.RETURNED_FOR_CORRECTION.getId()))
                .canWithdraw(application.getProcessState().equals(ProcessState.APPROVED.getId()))
                .canRecall(application.getProcessState().equals(ProcessState.APPROVAL_IN_PROGRESS.getId()))
                .build();
    }

    @Transactional
    public RecallApplicationResponse recallApplication(UUID id) {
        LeaveApplication application = leaveApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave application not found"));

        if (!ProcessState.APPROVAL_IN_PROGRESS.getId().equals(application.getProcessState())) {
            throw new RuntimeException("Only applications in APPROVAL_IN_PROGRESS state can be recalled");
        }

        application.setProcessState(ProcessState.RECALLED_FOR_CORRECTION.getId());
        application.setRecallDate(LocalDate.now());
        leaveApplicationRepository.save(application);

        return RecallApplicationResponse.builder()
                .id(application.getId())
                .processState(ProcessState.RECALLED_FOR_CORRECTION)
                .message("Leave application recalled successfully")
                .build();
    }
}
