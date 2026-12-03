package org.example.studentmanagementandacademicrecordsystemapi.mapper;

import org.example.studentmanagementandacademicrecordsystemapi.entity.StudentSignUp;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MapToStudentSignUp {

    private final PasswordEncoder passwordEncoder;

    public MapToStudentSignUp(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public StudentSignUp mapToEntity(org.example.studentmanagementandacademicrecordsystemapi.dto.StudentSignUpRequestDto dto) {
        if (dto == null) return null;
        StudentSignUp signUp = new StudentSignUp();
        signUp.setEmail(dto.getEmail());
        signUp.setName(dto.getName());
        signUp.setPhoneNo(dto.getPhoneNo());
        signUp.setPassword(passwordEncoder.encode(dto.getPassword()));
        signUp.setSignedUpAt(LocalDateTime.now());
        return signUp;
    }
}