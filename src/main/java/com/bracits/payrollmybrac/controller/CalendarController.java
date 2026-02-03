package com.bracits.payrollmybrac.controller;

import com.bracits.payrollmybrac.dto.ApiResponse;
import com.bracits.payrollmybrac.dto.CalendarDayDto;
import com.bracits.payrollmybrac.dto.HolidayDto;
import com.bracits.payrollmybrac.dto.TeamCalendarSummaryDto;
import com.bracits.payrollmybrac.service.CalendarService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calendar")
@RequiredArgsConstructor
public class CalendarController {

    private final CalendarService calendarService;

    @GetMapping("/self")
    public ResponseEntity<ApiResponse<List<CalendarDayDto>>> getSelfCalendar(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month,
            Authentication authentication) {

        int y = (year != null) ? year : LocalDate.now().getYear();
        int m = (month != null) ? month : LocalDate.now().getMonthValue();
        String employeeCode = authentication != null ? authentication.getName() : "GUEST"; // Fallback for dev

        List<CalendarDayDto> data = calendarService.getSelfCalendar(employeeCode, y, m);
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    @GetMapping("/team")
    public ResponseEntity<ApiResponse<TeamCalendarSummaryDto>> getTeamCalendar(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month,
            Authentication authentication) {

        int y = (year != null) ? year : LocalDate.now().getYear();
        int m = (month != null) ? month : LocalDate.now().getMonthValue();
        String managerId = authentication != null ? authentication.getName() : "GUEST";

        TeamCalendarSummaryDto data = calendarService.getTeamCalendar(managerId, y, m);
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    @GetMapping("/holidays")
    public ResponseEntity<ApiResponse<List<HolidayDto>>> getHolidays(
            /*@RequestParam(required = false) Integer year*/) {

        //int y = (year != null) ? year : LocalDate.now().getYear();
        List<HolidayDto> data = calendarService.getHolidays(LocalDate.now().getYear());
        return ResponseEntity.ok(ApiResponse.success(data));
    }
}
