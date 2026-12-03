package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.dto.CreatedStudentResponseDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentRequestDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentSummaryProjection;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Student;
import org.example.studentmanagementandacademicrecordsystemapi.exception.DuplicateResource;
import org.example.studentmanagementandacademicrecordsystemapi.exception.ResourceNotFound;
import org.example.studentmanagementandacademicrecordsystemapi.pointcuts.Auditable;
import org.example.studentmanagementandacademicrecordsystemapi.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    @Auditable(action = "CREATE_STUDENT", entity = "Student")
    public CreatedStudentResponseDto createStudent(StudentRequestDto dto) throws DuplicateResource {
        if (studentRepository.existsByEmailOrPhoneNoOrEnrollmentId(dto.getEmail(), dto.getPhoneNo(), dto.getEnrollmentId())) {
            throw new DuplicateResource("Student already exists with given email, phone, or enrollment ID.");
        }

        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setPassword(passwordEncoder.encode(dto.getPassword()));
        student.setPhoneNo(dto.getPhoneNo());
        student.setEnrollmentId(dto.getEnrollmentId());
        student.setDepartment(dto.getDepartment());
        student.setCurrentYear(dto.getCurrentYear());
        student.setDob(dto.getDob());
        student.setBloodGroup(dto.getBloodGroup());
        student.setEmergencyContact(dto.getEmergencyContact());
        student.setIsActive(true);
        student.setIsGraduated(false);

        Student saved = studentRepository.save(student);

        CreatedStudentResponseDto response = new CreatedStudentResponseDto();
        response.setId(saved.getId());
        response.setEnrollmentId(saved.getEnrollmentId());
        response.setEmail(saved.getEmail());
        response.setMessage("Student created successfully");
        return response;
    }

    @Transactional(readOnly = true)
    public Page<StudentSummaryProjection> searchStudents(String department, Integer currentYear, Double minCgpa, String search, Pageable pageable) {
        return studentRepository.searchStudents(department, currentYear, minCgpa, search, pageable);
    }

    @Transactional(readOnly = true)
    public Student getStudentById(Long id) throws ResourceNotFound {
        return studentRepository.findWithAddressById(id)
                .orElseThrow(() -> new ResourceNotFound("Student not found with id: " + id));
    }
}