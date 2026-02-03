package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.CompLeaveLog;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CompLeaveLogRepository extends JpaRepository<CompLeaveLog, UUID> {

    @Query("SELECT c FROM CompLeaveLog c WHERE c.employeeProfile.id = :employeeId AND (c.expiryDate IS NULL OR c.expiryDate >= :currentDate)")
    List<CompLeaveLog> findActiveByEmployeeId(@Param("employeeId") UUID employeeId,
            @Param("currentDate") LocalDate currentDate);

    @Query("SELECT c FROM CompLeaveLog c WHERE c.employeeProfile.id = :employeeId AND (c.expiryDate IS NULL OR c.expiryDate >= :currentDate)")
    Page<CompLeaveLog> findActiveByEmployeeId(@Param("employeeId") UUID employeeId,
            @Param("currentDate") LocalDate currentDate, Pageable pageable);
}
