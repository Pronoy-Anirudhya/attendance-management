package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.LeaveType;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveTypeRepository extends JpaRepository<LeaveType, UUID> {
}
