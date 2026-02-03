package com.bracits.payrollmybrac.repository;

import com.bracits.payrollmybrac.entity.LeaveProfile;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveProfileRepository extends JpaRepository<LeaveProfile, UUID> {
}
