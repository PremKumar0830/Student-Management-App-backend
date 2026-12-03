package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Course;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Student;
import org.example.studentmanagementandacademicrecordsystemapi.exception.AlreadyEnrolledException;
import org.example.studentmanagementandacademicrecordsystemapi.exception.CourseCapacityFullException;
import org.example.studentmanagementandacademicrecordsystemapi.exception.ResourceNotFound;
import org.example.studentmanagementandacademicrecordsystemapi.repository.CourseRepository;
import org.example.studentmanagementandacademicrecordsystemapi.repository.EnrollmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private StudentService studentService;

    @Mock
    private CourseService courseService;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private EnrollmentService enrollmentService;

    @Test
    void enrollStudent_WhenAlreadyEnrolled_ThrowsAlreadyEnrolledException() {
        when(enrollmentRepository.existsByStudentIdAndCourseIdAndSemester(anyLong(), anyLong(), anyInt()))
                .thenReturn(true);

        assertThrows(AlreadyEnrolledException.class, () -> enrollmentService.enrollStudent(1L, 101L, 3));
    }

    @Test
    void enrollStudent_WhenCourseCapacityFull_ThrowsCourseCapacityFullException() throws ResourceNotFound {
        when(enrollmentRepository.existsByStudentIdAndCourseIdAndSemester(anyLong(), anyLong(), anyInt()))
                .thenReturn(false);

        Student student = new Student();
        Course course = new Course();
        course.setMaxCapacity(60);
        course.setCurrentEnrollment(60); // Capacity full

        when(studentService.getStudentById(1L)).thenReturn(student);
        when(courseService.getCourseById(101L)).thenReturn(course);

        assertThrows(CourseCapacityFullException.class, () -> enrollmentService.enrollStudent(1L, 101L, 3));
        verify(enrollmentRepository, never()).save(any());
    }
}