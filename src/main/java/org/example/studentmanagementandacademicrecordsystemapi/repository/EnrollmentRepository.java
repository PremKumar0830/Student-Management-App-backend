package org.example.studentmanagementandacademicrecordsystemapi.repository;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndCourseIdAndSemester(Long studentId, Long courseId, Integer semester);

    // JOIN FETCH prevents N+1 when loading a student's enrolled courses
    @Query("SELECT e FROM Enrollment e JOIN FETCH e.course WHERE e.student.id = :studentId AND e.status = 'ENROLLED'")
    List<Enrollment> findActiveEnrollmentsWithCourseByStudentId(@Param("studentId") Long studentId);

    // JOIN FETCH prevents N+1 when loading course roster
    @Query("SELECT e FROM Enrollment e JOIN FETCH e.student WHERE e.course.id = :courseId AND e.status = 'ENROLLED'")
    List<Enrollment> findRosterByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT COALESCE(SUM(e.course.credits), 0) FROM Enrollment e WHERE e.student.id = :studentId AND e.semester = :semester AND e.status = 'ENROLLED'")
    Integer sumEnrolledCreditsForSemester(@Param("studentId") Long studentId, @Param("semester") Integer semester);
}