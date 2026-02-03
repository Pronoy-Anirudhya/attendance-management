package com.bracits.payrollmybrac.integration;

import com.bracits.payrollmybrac.AbstractIntegrationTest;
import com.bracits.payrollmybrac.entity.DayWiseLvVisitWfa;
import com.bracits.payrollmybrac.entity.Holiday;
import com.bracits.payrollmybrac.repository.DayWiseLvVisitWfaRepository;
import com.bracits.payrollmybrac.repository.HolidayRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
class CalendarIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DayWiseLvVisitWfaRepository dayWiseRepo;

    @Autowired
    private HolidayRepository holidayRepo;

    @BeforeEach
    void setUp() {
        dayWiseRepo.deleteAll();
        holidayRepo.deleteAll();
    }

    @Test
    @WithMockUser(username = "1001")
    void getSelfCalendar_Integration() throws Exception {
        // Seed Data
        DayWiseLvVisitWfa record = DayWiseLvVisitWfa.builder()
                .pin("1001")
                .generateDate(LocalDateTime.of(2026, 2, 1, 0, 0))
                .flag("P") // Present
                .build();
        dayWiseRepo.save(record);

        mockMvc.perform(get("/api/calendar/self")
                .param("year", "2026")
                .param("month", "2")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isSuccess").value(true))
                .andExpect(jsonPath("$.data[0].status").value("PRESENT"));
    }

    @Test
    @WithMockUser(username = "1001")
    void getHolidays_Integration() throws Exception {
        // Seed Data
        Holiday holiday = Holiday.builder()
                .id(UUID.randomUUID())
                .dateFrom(LocalDate.of(2026, 3, 26))
                .dateTo(LocalDate.of(2026, 3, 26))
                .name("Independence Day")
                .build();
        holidayRepo.save(holiday);

        mockMvc.perform(get("/api/calendar/holidays")
                .param("year", "2026")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isSuccess").value(true))
                .andExpect(jsonPath("$.data[0].name").value("Independence Day"));
    }
}
