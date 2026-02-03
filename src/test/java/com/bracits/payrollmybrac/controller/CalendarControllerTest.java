package com.bracits.payrollmybrac.controller;

import com.bracits.payrollmybrac.dto.CalendarDayDto;
import com.bracits.payrollmybrac.dto.HolidayDto;
import com.bracits.payrollmybrac.service.CalendarService;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CalendarController.class)
class CalendarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CalendarService calendarService;

    @Test
    @WithMockUser(username = "EMP001")
    void getSelfCalendar_ShouldReturnSuccess() throws Exception {
        CalendarDayDto day = CalendarDayDto.builder()
                .date(LocalDate.now())
                .status("PRESENT")
                .build();

        when(calendarService.getSelfCalendar(anyString(), anyInt(), anyInt()))
                .thenReturn(List.of(day));

        mockMvc.perform(get("/api/calendar/self")
                .param("year", "2026")
                .param("month", "2")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isSuccess").value(true))
                .andExpect(jsonPath("$.data[0].status").value("PRESENT"));
    }

    @Test
    @WithMockUser(username = "EMP001")
    void getHolidays_ShouldReturnSuccess() throws Exception {
        HolidayDto holiday = HolidayDto.builder()
                .date(LocalDate.of(2026, 12, 16))
                .name("Victory Day")
                .build();

        when(calendarService.getHolidays(anyInt()))
                .thenReturn(List.of(holiday));

        mockMvc.perform(get("/api/calendar/holidays")
                .param("year", "2026")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isSuccess").value(true))
                .andExpect(jsonPath("$.data[0].name").value("Victory Day"));
    }
}
