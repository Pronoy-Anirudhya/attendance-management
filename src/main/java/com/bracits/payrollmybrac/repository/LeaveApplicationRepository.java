package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.LeaveApplication;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveApplicationRepository
        extends JpaRepository<LeaveApplication, UUID>, JpaSpecificationExecutor<LeaveApplication> {
}
