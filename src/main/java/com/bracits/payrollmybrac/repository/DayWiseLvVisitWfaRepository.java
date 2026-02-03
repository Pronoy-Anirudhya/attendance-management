package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.DayWiseLvVisitWfa;
import com.bracits.payrollmybrac.entity.DayWiseLvVisitWfaId;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DayWiseLvVisitWfaRepository extends JpaRepository<DayWiseLvVisitWfa, DayWiseLvVisitWfaId> {

    List<DayWiseLvVisitWfa> findByPinAndGenerateDateBetween(String pin, LocalDateTime startDate, LocalDateTime endDate);

    // For team aggregation, we might need a custom query or list by Pins
    List<DayWiseLvVisitWfa> findByPinInAndGenerateDateBetween(List<String> pins, LocalDateTime startDate,
            LocalDateTime endDate);
}
