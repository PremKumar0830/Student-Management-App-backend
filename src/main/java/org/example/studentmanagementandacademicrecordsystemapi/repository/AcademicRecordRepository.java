package org.example.studentmanagementandacademicrecordsystemapi.repository;

import org.example.studentmanagementandacademicrecordsystemapi.dto.TranscriptProjection;
import org.example.studentmanagementandacademicrecordsystemapi.entity.AcademicRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AcademicRecordRepository extends JpaRepository<AcademicRecord, Long> {

    Optional<AcademicRecord> findByStudentIdAndCourseIdAndSemester(Long studentId, Long courseId, Integer semester);

    boolean existsByStudentIdAndCourseIdAndGradeNot(Long studentId, Long courseId, String failingGrade);

    @Query("""
        SELECT ar.semester AS semester,
               ar.grade AS grade,
               ar.gradePoints AS gradePoints,
               c.courseCode AS courseCode,
               c.title AS courseTitle,
               c.credits AS courseCredits
        FROM AcademicRecord ar
        JOIN ar.course c
        WHERE ar.student.id = :studentId
        ORDER BY ar.semester ASC
    """)
    List<TranscriptProjection> findTranscriptByStudentId(@Param("studentId") Long studentId);

    @Query("""
        SELECT ar.semester AS semester,
               ar.grade AS grade,
               ar.gradePoints AS gradePoints,
               c.courseCode AS courseCode,
               c.title AS courseTitle,
               c.credits AS courseCredits
        FROM AcademicRecord ar
        JOIN ar.course c
        WHERE ar.student.id = :studentId AND ar.semester = :semester
    """)
    List<TranscriptProjection> findSemesterGrades(@Param("studentId") Long studentId, @Param("semester") Integer semester);

    @Modifying
    @Query("UPDATE AcademicRecord ar SET ar.isLocked = true WHERE ar.semester = :semester")
    int lockRecordsBySemester(@Param("semester") Integer semester);
}