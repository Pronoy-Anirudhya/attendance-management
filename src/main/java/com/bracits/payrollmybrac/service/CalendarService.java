package com.bracits.payrollmybrac.service;

import com.bracits.payrollmybrac.dto.CalendarDayDto;
import com.bracits.payrollmybrac.dto.DailyTeamStats;
import com.bracits.payrollmybrac.dto.HolidayDto;
import com.bracits.payrollmybrac.dto.TeamCalendarSummaryDto;
import com.bracits.payrollmybrac.entity.DayWiseLvVisitWfa;
import com.bracits.payrollmybrac.repository.DayWiseLvVisitWfaRepository;
import com.bracits.payrollmybrac.repository.HolidayRepository;
import com.bracits.payrollmybrac.mapper.CalendarMapper;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CalendarService {

    private final DayWiseLvVisitWfaRepository dayWiseRepo;
    private final HolidayRepository holidayRepo;
    private final CalendarMapper calendarMapper;

    public List<CalendarDayDto> getSelfCalendar(String employeeCode, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();

        List<DayWiseLvVisitWfa> records = dayWiseRepo.findByPinAndGenerateDateBetween(
                employeeCode, startDate.atStartOfDay(), endDate.atTime(23, 59, 59));

        return records.stream()
                .map(calendarMapper::toDto)
                .collect(Collectors.toList());
    }

    public TeamCalendarSummaryDto getTeamCalendar(String managerId, int year, int month) {
        // Mocking team members for now
        List<String> teamPins = List.of("1001", "1002", "1003"); // Replace with actual hierarchy lookup

        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();

        List<DayWiseLvVisitWfa> records = dayWiseRepo.findByPinInAndGenerateDateBetween(
                teamPins, startDate.atStartOfDay(), endDate.atTime(23, 59, 59));

        Map<String, DailyTeamStats> statsMap = new HashMap<>();

        // Group by Date
        Map<LocalDate, List<DayWiseLvVisitWfa>> byDate = records.stream()
                .collect(Collectors.groupingBy(r -> r.getGenerateDate().toLocalDate()));

        byDate.forEach((date, dailyRecords) -> {
            int present = 0, absent = 0, leave = 0, wfh = 0;
            for (DayWiseLvVisitWfa r : dailyRecords) {
                String status = calendarMapper.mapStatus(r.getFlag());
                switch (status) {
                    case "PRESENT" -> present++;
                    case "ABSENT" -> absent++;
                    case "LEAVE" -> leave++;
                    case "WFH" -> wfh++;
                }
            }
            statsMap.put(date.toString(), new DailyTeamStats(present, absent, leave, wfh));
        });

        return TeamCalendarSummaryDto.builder()
                .totalMembers(teamPins.size())
                .dailyStats(statsMap)
                .build();
    }

    public List<HolidayDto> getHolidays(int year) {
        return holidayRepo.findAll().stream()
                .map(calendarMapper::toDto)
                .collect(Collectors.toList());
    }
}
