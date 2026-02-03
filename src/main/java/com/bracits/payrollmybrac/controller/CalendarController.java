package com.bracits.payrollmybrac.controller;

import com.bracits.payrollmybrac.dto.ApiResponse;
import com.bracits.payrollmybrac.dto.response.DailyEventResponse;
import com.bracits.payrollmybrac.dto.response.HolidayResponse;
import com.bracits.payrollmybrac.dto.response.TeamDailySummaryResponse;
import com.bracits.payrollmybrac.service.CalendarService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/calendar")
@RequiredArgsConstructor
public class CalendarController {

    private final CalendarService calendarService;

    @GetMapping("/events/employee/{employeeId}")
    public ResponseEntity<ApiResponse<List<DailyEventResponse>>> getEmployeeEvents(
            @PathVariable UUID employeeId,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(ApiResponse.success(calendarService.getEmployeeEvents(employeeId, month, year)));
    }

    @GetMapping("/holidays")
    public ResponseEntity<ApiResponse<List<HolidayResponse>>> getHolidays(
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(ApiResponse.success(calendarService.getHolidays(month, year)));
    }

    @GetMapping("/supervisor/team-summary")
    public ResponseEntity<ApiResponse<List<TeamDailySummaryResponse>>> getTeamSummary(
            @RequestParam UUID supervisorId,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(ApiResponse.success(calendarService.getTeamSummary(supervisorId, month, year)));
    }
}
