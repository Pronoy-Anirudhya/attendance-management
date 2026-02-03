package com.bracits.payrollmybrac.mapper;

import com.bracits.payrollmybrac.dto.CalendarDayDto;
import com.bracits.payrollmybrac.dto.HolidayDto;
import com.bracits.payrollmybrac.entity.DayWiseLvVisitWfa;
import com.bracits.payrollmybrac.entity.Holiday;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface CalendarMapper {

    @Mapping(target = "date", source = "generateDate")
    @Mapping(target = "status", source = "flag", qualifiedByName = "mapStatus")
    @Mapping(target = "dayName", expression = "java(entity.getGenerateDate().getDayOfWeek().toString())")
    @Mapping(target = "eventTitle", ignore = true)
    @Mapping(target = "colorCode", ignore = true)
    CalendarDayDto toDto(DayWiseLvVisitWfa entity);

    @Mapping(target = "date", source = ".", qualifiedByName = "mapHolidayDate")
    @Mapping(target = "type", constant = "Public")
    HolidayDto toDto(Holiday entity);

    @Named("mapHolidayDate")
    default java.time.LocalDate mapHolidayDate(Holiday entity) {
        if (entity == null || entity.getMonth() == null || entity.getDay() == null) {
            return null;
        }
        return java.time.LocalDate.of(java.time.LocalDate.now().getYear(), entity.getMonth(), entity.getDay());
    }

    @Named("mapStatus")
    default String mapStatus(String flag) {
        if (flag == null)
            return "UNKNOWN";
        // Simple mapping based on assumption. Adjust as needed.
        if (flag.contains("P"))
            return "PRESENT";
        if (flag.contains("A"))
            return "ABSENT";
        if (flag.contains("L"))
            return "LEAVE";
        if (flag.contains("W"))
            return "WEEKEND";
        if (flag.contains("H"))
            return "HOLIDAY";
        return "UNKNOWN";
    }
}
