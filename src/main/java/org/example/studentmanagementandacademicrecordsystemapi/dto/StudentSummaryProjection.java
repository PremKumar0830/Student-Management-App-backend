package org.example.studentmanagementandacademicrecordsystemapi.dto;

public interface StudentSummaryProjection {
    Long getId();
    String getFirstName();
    String getLastName();
    String getEmail();
    String getEnrollmentId();
    String getDepartment();
    int getCurrentYear();
    Double getCgpa();
    String getAddressCity(); // Spring Data JPA automatically joins Address without N+1!
}