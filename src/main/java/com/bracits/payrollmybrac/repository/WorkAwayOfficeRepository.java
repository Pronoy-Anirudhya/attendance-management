package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.WorkAwayOffice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface WorkAwayOfficeRepository
        extends JpaRepository<WorkAwayOffice, UUID>, JpaSpecificationExecutor<WorkAwayOffice> {
}
