package com.suza.clearance_system.service;

import com.suza.clearance_system.entity.ClearanceRequest;
import com.suza.clearance_system.repository.ClearanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClearanceService {

    @Autowired
    private ClearanceRepository clearanceRepository;

    /**
     * Saves an initial clearance submission after verifying the student hasn't submitted already.
     */
    public ClearanceRequest submitRequest(ClearanceRequest request) {
        // Check if a clearance record already exists for this registration number
        Optional<ClearanceRequest> existingRequest = clearanceRepository.findByRegistrationNo(request.getRegistrationNo());
        
        if (existingRequest.isPresent()) {
            throw new IllegalStateException("Clearance request already submitted. Duplicate applications are not allowed for registration number: " + request.getRegistrationNo());
        }
        
        return clearanceRepository.save(request);
    }

    public List<ClearanceRequest> getAllRequests() {
        return clearanceRepository.findAll();
    }

    public Optional<ClearanceRequest> getRequestByRegNo(String registrationNo) {
        return clearanceRepository.findByRegistrationNo(registrationNo);
    }

    public ClearanceRequest updateDepartmentStatus(Long id, String department, String status, String comments) {
        ClearanceRequest request = clearanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Clearance record with ID " + id + " was not found."));

        switch (department.toLowerCase()) {
            case "library":
                request.setLibraryStatus(status);
                break;
            case "finance":
                request.setFinanceStatus(status);
                break;
            case "administration":
                request.setAdministrationStatus(status);
                break;
            default:
                throw new IllegalArgumentException("Invalid department parameter specified: " + department);
        }

        if ("REJECTED".equalsIgnoreCase(status)) {
            request.setRejectionComments(comments);
            request.setFullyCleared(false);
        } else {
            if ("APPROVED".equalsIgnoreCase(request.getLibraryStatus()) &&
                "APPROVED".equalsIgnoreCase(request.getFinanceStatus()) &&
                "APPROVED".equalsIgnoreCase(request.getAdministrationStatus())) {
                
                request.setFullyCleared(true);
                request.setRejectionComments(null);
            }
        }

        return clearanceRepository.save(request);
    }
}