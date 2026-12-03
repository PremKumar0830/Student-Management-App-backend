package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.dto.CreatedStudentResponseDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentRequestDto;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Student;
import org.example.studentmanagementandacademicrecordsystemapi.exception.DuplicateResource;
import org.example.studentmanagementandacademicrecordsystemapi.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudent_WhenDuplicateExists_ThrowsDuplicateResourceException() {
        StudentRequestDto dto = new StudentRequestDto();
        dto.setEmail("test@nist.edu");
        dto.setPhoneNo("9876543210");
        dto.setEnrollmentId("2026CSE001");

        when(studentRepository.existsByEmailOrPhoneNoOrEnrollmentId(anyString(), anyString(), anyString()))
                .thenReturn(true);

        assertThrows(DuplicateResource.class, () -> studentService.createStudent(dto));
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void createStudent_WhenValid_SavesAndReturnsDto() throws DuplicateResource {
        StudentRequestDto dto = new StudentRequestDto();
        dto.setFirstName("Prem");
        dto.setEmail("prem@nist.edu");
        dto.setPassword("password");

        Student savedStudent = new Student();
        savedStudent.setId(1L);
        savedStudent.setEmail("prem@nist.edu");
        savedStudent.setEnrollmentId("2026CSE001");

        when(studentRepository.existsByEmailOrPhoneNoOrEnrollmentId(any(), any(), any())).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("hashed_password");
        when(studentRepository.save(any(Student.class))).thenReturn(savedStudent);

        CreatedStudentResponseDto response = studentService.createStudent(dto);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("prem@nist.edu", response.getEmail());
        verify(studentRepository, times(1)).save(any(Student.class));
    }
}