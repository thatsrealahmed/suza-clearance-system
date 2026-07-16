package com.suza.clearance_system.repository;

import com.suza.clearance_system.entity.ClearanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for handling PostgreSQL operations for Clearance Requests.
 */
@Repository
public interface ClearanceRepository extends JpaRepository<ClearanceRequest, Long> {
    
    /**
     * Custom query method to find a clearance request using the student's registration number.
     */
    Optional<ClearanceRequest> findByRegistrationNo(String registrationNo);
}