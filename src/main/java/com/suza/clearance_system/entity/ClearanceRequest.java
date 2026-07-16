package com.suza.clearance_system.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity class representing a student clearance record in the database.
 * Maps directly to the 'clearance_requests' table.
 */
@Entity
@Table(name = "clearance_requests")
public class ClearanceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(name = "registration_no", nullable = false, unique = true)
    private String registrationNo;

    @Column(name = "programme", nullable = false)
    private String programme;

    // Status trackers for different mandatory university departments
    @Column(name = "library_status")
    private String libraryStatus = "PENDING"; // Possible values: PENDING, APPROVED, REJECTED

    @Column(name = "finance_status")
    private String financeStatus = "PENDING";

    @Column(name = "administration_status")
    private String administrationStatus = "PENDING";

    @Column(name = "is_fully_cleared")
    private boolean isFullyCleared = false;

    @Column(name = "rejection_comments")
    private String rejectionComments;

    @Column(name = "submission_date")
    private LocalDateTime submissionDate;

    // Default Constructor
    public ClearanceRequest() {
        this.submissionDate = LocalDateTime.now();
    }

    // Parameterized Constructor
    public ClearanceRequest(String studentName, String registrationNo, String programme) {
        this.studentName = studentName;
        this.registrationNo = registrationNo;
        this.programme = programme;
        this.submissionDate = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegistrationNo() { return registrationNo; }
    public void setRegistrationNo(String registrationNo) { this.registrationNo = registrationNo; }

    public String getProgramme() { return programme; }
    public void setProgramme(String programme) { this.programme = programme; }

    public String getLibraryStatus() { return libraryStatus; }
    public void setLibraryStatus(String libraryStatus) { this.libraryStatus = libraryStatus; }

    public String getFinanceStatus() { return financeStatus; }
    public void setFinanceStatus(String financeStatus) { this.financeStatus = financeStatus; }

    public String getAdministrationStatus() { return administrationStatus; }
    public void setAdministrationStatus(String administrationStatus) { this.administrationStatus = administrationStatus; }

    public boolean isFullyCleared() { return isFullyCleared; }
    public void setFullyCleared(boolean fullyCleared) { this.isFullyCleared = fullyCleared; }

    public String getRejectionComments() { return rejectionComments; }
    public void setRejectionComments(String rejectionComments) { this.rejectionComments = rejectionComments; }

    public LocalDateTime getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDateTime submissionDate) { this.submissionDate = submissionDate; }
}