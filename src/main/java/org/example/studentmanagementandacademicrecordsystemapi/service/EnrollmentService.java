package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Course;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Enrollment;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Student;
import org.example.studentmanagementandacademicrecordsystemapi.exception.AlreadyEnrolledException;
import org.example.studentmanagementandacademicrecordsystemapi.exception.CourseCapacityFullException;
import org.example.studentmanagementandacademicrecordsystemapi.exception.ResourceNotFound;
import org.example.studentmanagementandacademicrecordsystemapi.pointcuts.Auditable;
import org.example.studentmanagementandacademicrecordsystemapi.repository.CourseRepository;
import org.example.studentmanagementandacademicrecordsystemapi.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentService studentService, CourseService courseService, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
        this.courseRepository = courseRepository;
    }

    @Transactional
    @Auditable(action = "ENROLL_STUDENT", entity = "Enrollment")
    public Enrollment enrollStudent(Long studentId, Long courseId, Integer semester) throws AlreadyEnrolledException, CourseCapacityFullException, ResourceNotFound {
        if (enrollmentRepository.existsByStudentIdAndCourseIdAndSemester(studentId, courseId, semester)) {
            throw new AlreadyEnrolledException("Student is already enrolled in this course for the semester.");
        }

        Student student = studentService.getStudentById(studentId);
        Course course = courseService.getCourseById(courseId);

        if (course.getCurrentEnrollment() >= course.getMaxCapacity()) {
            throw new CourseCapacityFullException("Course capacity is full.");
        }

        course.setCurrentEnrollment(course.getCurrentEnrollment() + 1);
        courseRepository.save(course);

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester(semester);
        enrollment.setStatus("ENROLLED");

        return enrollmentRepository.save(enrollment);
    }

    @Transactional
    @Auditable(action = "DROP_COURSE", entity = "Enrollment")
    public void dropCourse(Long enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        enrollment.setStatus("DROPPED");
        Course course = enrollment.getCourse();
        course.setCurrentEnrollment(course.getCurrentEnrollment() - 1);

        courseRepository.save(course);
        enrollmentRepository.save(enrollment);
    }

    @Transactional(readOnly = true)
    public List<Enrollment> getStudentActiveCourses(Long studentId) {
        return enrollmentRepository.findActiveEnrollmentsWithCourseByStudentId(studentId);
    }

    @Transactional(readOnly = true)
    public List<Enrollment> getCourseRoster(Long courseId) {
        return enrollmentRepository.findRosterByCourseId(courseId);
    }
}