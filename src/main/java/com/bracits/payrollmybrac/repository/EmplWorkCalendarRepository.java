package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.EmplWorkCalendar;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmplWorkCalendarRepository extends JpaRepository<EmplWorkCalendar, UUID> {

    List<EmplWorkCalendar> findByEmployeeProfileIdAndDutyDateBetween(UUID employeeProfileId, LocalDate startDate,
            LocalDate endDate);
}
