package com.bracits.payrollmybrac.controller;

import com.bracits.payrollmybrac.dto.response.WorkAwayOfficeResponse;
import com.bracits.payrollmybrac.service.WorkAwayOfficeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/work-away-applications")
@RequiredArgsConstructor
public class WorkAwayOfficeController {

    private final WorkAwayOfficeService workAwayOfficeService;

    @GetMapping
    public ResponseEntity<Page<WorkAwayOfficeResponse>> getWorkAwayApplications(
            @RequestParam(name = "userId") UUID userId,
            @RequestParam(name = "fromDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(name = "toDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(name = "workAwayType", required = false) Integer workAwayType,
            @RequestParam(name = "status", required = false) Integer status,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<WorkAwayOfficeResponse> response = workAwayOfficeService.getWorkAwayApplications(userId, fromDate, toDate,
                workAwayType, status, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/recents")
    public ResponseEntity<Page<WorkAwayOfficeResponse>> getRecentWorkAwayApplications(
            @RequestParam(name = "userId") UUID userId) {
        Page<WorkAwayOfficeResponse> response = workAwayOfficeService.getRecentWorkAwayApplications(userId);
        return ResponseEntity.ok(response);
    }
}
