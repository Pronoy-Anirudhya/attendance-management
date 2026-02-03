package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.CompLeaveLog;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompLeaveLogRepository extends JpaRepository<CompLeaveLog, UUID> {
}
