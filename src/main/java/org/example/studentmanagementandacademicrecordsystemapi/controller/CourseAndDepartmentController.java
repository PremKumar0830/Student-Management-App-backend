package org.example.studentmanagementandacademicrecordsystemapi.controller;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Course;
import org.example.studentmanagementandacademicrecordsystemapi.exception.ResourceNotFound;
import org.example.studentmanagementandacademicrecordsystemapi.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseAndDepartmentController {

    private final CourseService courseService;

    public CourseAndDepartmentController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<Page<Course>> getAllCourses(Pageable pageable) {
        return ResponseEntity.ok(courseService.getAllCourses(pageable));
    }

    @GetMapping("/{coursesId}")
    public ResponseEntity<Course> getCourse(@PathVariable Long coursesId) throws ResourceNotFound {
        return ResponseEntity.ok(courseService.getCourseById(coursesId));
    }

    @GetMapping("/{coursesId}/prerequisites")
    public ResponseEntity<Set<Course>> getCoursePrerequisites(@PathVariable Long coursesId) throws ResourceNotFound {
        return ResponseEntity.ok(courseService.getCoursePrerequisites(coursesId));
    }
}