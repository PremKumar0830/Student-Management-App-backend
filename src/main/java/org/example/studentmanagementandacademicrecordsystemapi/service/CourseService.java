package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Course;
import org.example.studentmanagementandacademicrecordsystemapi.exception.ResourceNotFound;
import org.example.studentmanagementandacademicrecordsystemapi.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional(readOnly = true)
    public Page<Course> getAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Course getCourseById(Long courseId) throws ResourceNotFound {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFound("Course not found with id: " + courseId));
    }

    @Transactional(readOnly = true)
    public Set<Course> getCoursePrerequisites(Long courseId) throws ResourceNotFound {
        Course course = courseRepository.findWithPrerequisitesById(courseId)
                .orElseThrow(() -> new ResourceNotFound("Course not found with id: " + courseId));
        return course.getPrerequisites();
    }
}