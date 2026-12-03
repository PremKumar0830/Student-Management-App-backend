package org.example.studentmanagementandacademicrecordsystemapi.repository;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCourseCode(String courseCode);

    @EntityGraph(attributePaths = {"prerequisites"})
    Optional<Course> findWithPrerequisitesById(Long id);

    Page<Course> findByDepartmentIgnoreCase(String department, Pageable pageable);
}