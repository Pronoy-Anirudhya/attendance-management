package com.bracits.payrollmybrac.service;

import com.bracits.payrollmybrac.dto.response.DailyEventResponse;
import com.bracits.payrollmybrac.dto.response.HolidayResponse;
import com.bracits.payrollmybrac.dto.response.TeamDailySummaryResponse;
import com.bracits.payrollmybrac.entity.AttendSummaryDaily;
import com.bracits.payrollmybrac.repository.AttendSummaryDailyRepository;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CalendarService {

    private final AttendSummaryDailyRepository attendSummaryDailyRepository;

    @Transactional(readOnly = true)
    public List<DailyEventResponse> getEmployeeEvents(UUID employeeId, int month, int year) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate start = yearMonth.atDay(1);
        LocalDate end = yearMonth.atEndOfMonth();

        List<AttendSummaryDaily> summaries = attendSummaryDailyRepository.findByEmployeeIdAndDateRange(employeeId,
                start, end);

        return summaries.stream()
                .map(this::mapToEventResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<HolidayResponse> getHolidays(int month, int year) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate start = yearMonth.atDay(1);
        LocalDate end = yearMonth.atEndOfMonth();

        // For holidays, we can just query for any records marked as holiday in the date
        // range.
        // Assuming holidays are global or at least we pick unique ones by date.
        // Or we can assume 'Active' holidays are what we want.
        // Simpler approach: distinct holidays from repository.
        // But for now, let's just fetch all marked holidays and deduplicate by date if
        // multiple employees have it.
        // Actually, repository query `findHolidays` returns all matching rows.
        // We should distinct by date/name to avoid duplicates if query returns
        // employee-specific rows.
        List<AttendSummaryDaily> holidays = attendSummaryDailyRepository.findHolidays(start, end);

        return holidays.stream()
                .map(h -> HolidayResponse.builder()
                        .date(h.getAttenDate())
                        .name(h.getDayName()) // Assuming DayName holds holiday name like "Eid" or just "Holiday"
                        .description("Public Holiday") // Placeholder or field from entity if exists
                        .build())
                .distinct() // distinct based on @Data equals/hashCode (might need refining if IDs differ)
                .filter(distinctByKey(HolidayResponse::getDate)) // Custom distinct filter helper would be better
                .collect(Collectors.toList());
    }

    // Quick helper for distinct by key
    private static <T> java.util.function.Predicate<T> distinctByKey(
            java.util.function.Function<? super T, ?> keyExtractor) {
        java.util.Map<Object, Boolean> seen = new java.util.concurrent.ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }

    @Transactional(readOnly = true)
    public List<TeamDailySummaryResponse> getTeamSummary(UUID supervisorId, int month, int year) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate start = yearMonth.atDay(1);
        LocalDate end = yearMonth.atEndOfMonth();

        List<Object[]> results = attendSummaryDailyRepository.findTeamSummaryBySupervisor(supervisorId, start, end);

        return results.stream()
                .map(row -> TeamDailySummaryResponse.builder()
                        .date((LocalDate) row[0])
                        .totalPresent((Long) row[1])
                        .totalAbsent((Long) row[2])
                        .totalOnLeave((Long) row[3])
                        .totalLate((Long) row[4])
                        .totalHoliday((Long) row[5])
                        .build())
                .collect(Collectors.toList());
    }

    private DailyEventResponse mapToEventResponse(AttendSummaryDaily summary) {
        String status = "Unknown";
        String color = "#808080"; // Grey

        if (Boolean.TRUE.equals(summary.getPresent())) {
            status = "Present";
            color = "#28a745"; // Green
        } else if (Boolean.TRUE.equals(summary.getAbsent())) {
            status = "Absent";
            color = "#dc3545"; // Red
        } else if (Boolean.TRUE.equals(summary.getOnLeave())) {
            status = "Leave";
            color = "#ffc107"; // Orange
        } else if (Boolean.TRUE.equals(summary.getHoliday())) {
            status = "Holiday";
            color = "#17a2b8"; // Blue
        } else if (Boolean.TRUE.equals(summary.getWeekend())) {
            status = "Weekend";
            color = "#6c757d"; // Dark Grey
        }

        return DailyEventResponse.builder()
                .date(summary.getAttenDate())
                .dayName(summary.getDayName())
                .status(status)
                .eventColor(color)
                .isPresent(Boolean.TRUE.equals(summary.getPresent()))
                .isAbsent(Boolean.TRUE.equals(summary.getAbsent()))
                .isOnLeave(Boolean.TRUE.equals(summary.getOnLeave()))
                .isHoliday(Boolean.TRUE.equals(summary.getHoliday()))
                .isWeekend(Boolean.TRUE.equals(summary.getWeekend()))
                .isLate(Boolean.TRUE.equals(summary.getLateIn()))
                .leaveType(null) // Can fetch if we join with LeaveApplication or assume separate API
                .build();
    }
}
