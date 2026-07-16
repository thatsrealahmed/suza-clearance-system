package com.suza.clearance_system.controller;

import com.suza.clearance_system.entity.ClearanceRequest;
import com.suza.clearance_system.service.ClearanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clearance")
@CrossOrigin(origins = "*")
public class ClearanceController {

    @Autowired
    private ClearanceService clearanceService;

    /**
     * Endpoint to register a new clearance application request.
     * Route: POST http://localhost:8080/api/clearance
     */
    @PostMapping
    public ResponseEntity<?> createRequest(@RequestBody ClearanceRequest request) {
        try {
            ClearanceRequest savedRequest = clearanceService.submitRequest(request);
            return ResponseEntity.ok(savedRequest);
        } catch (IllegalStateException e) {
            // Returns a 400 Bad Request with the custom duplicate validation message
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            // Catch-all for any other unexpected database or system execution errors
            return ResponseEntity.internalServerError().body("An unexpected error occurred: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<ClearanceRequest>> fetchAllRequests() {
        return ResponseEntity.ok(clearanceService.getAllRequests());
    }

    @GetMapping("/track/{registrationNo}")
    public ResponseEntity<ClearanceRequest> trackStatus(@PathVariable String registrationNo) {
        return clearanceService.getRequestByRegNo(registrationNo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/review")
    public ResponseEntity<?> processReview(
            @PathVariable Long id,
            @RequestParam String department,
            @RequestParam String status,
            @RequestParam(required = false) String comments) {
        try {
            ClearanceRequest updatedRequest = clearanceService.updateDepartmentStatus(id, department, status, comments);
            return ResponseEntity.ok(updatedRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}