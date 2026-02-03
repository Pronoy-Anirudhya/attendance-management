package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.AttendSummaryDaily;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendSummaryDailyRepository extends JpaRepository<AttendSummaryDaily, UUID> {

    @Query("SELECT a FROM AttendSummaryDaily a WHERE a.employeeProfile.id = :employeeId AND a.attenDate BETWEEN :startDate AND :endDate ORDER BY a.attenDate ASC")
    List<AttendSummaryDaily> findByEmployeeIdAndDateRange(@Param("employeeId") UUID employeeId,
            @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("SELECT a.attenDate, " +
            "SUM(CASE WHEN a.present = true THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN a.absent = true THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN a.onLeave = true THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN a.lateIn = true THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN a.holiday = true THEN 1 ELSE 0 END) " +
            "FROM AttendSummaryDaily a " +
            "WHERE a.employeeProfile.manager.id = :supervisorId " + // Assuming direct report check via manager ID
            "AND a.attenDate BETWEEN :startDate AND :endDate " +
            "GROUP BY a.attenDate " +
            "ORDER BY a.attenDate ASC")
    List<Object[]> findTeamSummaryBySupervisor(@Param("supervisorId") UUID supervisorId,
            @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("SELECT a FROM AttendSummaryDaily a WHERE a.holiday = true AND a.attenDate BETWEEN :startDate AND :endDate ORDER BY a.attenDate ASC")
    List<AttendSummaryDaily> findHolidays(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
