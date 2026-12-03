package org.example.studentmanagementandacademicrecordsystemapi.repository;

import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentSummaryProjection;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEnrollmentId(String enrollmentId);
    Optional<Student> findByEmail(String email);
    Optional<Student> findByPhoneNo(String phoneNo); // Add this line
    boolean existsByEmailOrPhoneNoOrEnrollmentId(String email, String phoneNo, String enrollmentId);

    // Avoids N+1 problem when fetching a single student with their address
    @EntityGraph(attributePaths = {"address"})
    Optional<Student> findWithAddressById(Long id);

    // Multi-field search + DTO projection + Pageable (Single SQL query, zero N+1 selects)
    @Query("""
        SELECT s.id AS id,
               s.firstName AS firstName,
               s.lastName AS lastName,
               s.email AS email,
               s.enrollmentId AS enrollmentId,
               s.department AS department,
               s.currentYear AS currentYear,
               s.cgpa AS cgpa,
               a.city AS addressCity
        FROM Student s
        LEFT JOIN s.address a
        WHERE (:department IS NULL OR LOWER(s.department) = LOWER(:department))
          AND (:currentYear IS NULL OR s.currentYear = :currentYear)
          AND (:minCgpa IS NULL OR s.cgpa >= :minCgpa)
          AND (:search IS NULL OR LOWER(s.firstName) LIKE LOWER(CONCAT('%', :search, '%'))
                               OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :search, '%'))
                               OR LOWER(s.enrollmentId) LIKE LOWER(CONCAT('%', :search, '%')))
    """)
    Page<StudentSummaryProjection> searchStudents(
            @Param("department") String department,
            @Param("currentYear") Integer currentYear,
            @Param("minCgpa") Double minCgpa,
            @Param("search") String search,
            Pageable pageable
    );
}