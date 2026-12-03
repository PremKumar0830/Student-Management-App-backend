package org.example.studentmanagementandacademicrecordsystemapi.controller;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Enrollment;
import org.example.studentmanagementandacademicrecordsystemapi.exception.AlreadyEnrolledException;
import org.example.studentmanagementandacademicrecordsystemapi.exception.CourseCapacityFullException;
import org.example.studentmanagementandacademicrecordsystemapi.exception.ResourceNotFound;
import org.example.studentmanagementandacademicrecordsystemapi.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/enrollment")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/student/{studentId}/course/{courseId}/semester/{semester}")
    public ResponseEntity<Enrollment> addStudentForACourse(@PathVariable Long studentId, @PathVariable Long courseId, @PathVariable Integer semester) throws AlreadyEnrolledException, ResourceNotFound, CourseCapacityFullException {
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId, semester);
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollment);
    }

    @DeleteMapping("/{enrollmentId}")
    public ResponseEntity<String> dropCourse(@PathVariable Long enrollmentId) {
        enrollmentService.dropCourse(enrollmentId);
        return ResponseEntity.ok("Course dropped successfully");
    }

    @GetMapping("/student/{studentId}/active")
    public ResponseEntity<List<Enrollment>> getStudentActiveCourses(@PathVariable Long studentId) {
        return ResponseEntity.ok(enrollmentService.getStudentActiveCourses(studentId));
    }

    @GetMapping("/courses/{courseId}/roster")
    public ResponseEntity<List<Enrollment>> getStudentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.getCourseRoster(courseId));
    }
}