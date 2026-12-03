package org.example.studentmanagementandacademicrecordsystemapi.mapper;

import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentSignUpResponseDto;
import org.example.studentmanagementandacademicrecordsystemapi.entity.StudentSignUp;
import org.springframework.stereotype.Component;

@Component
public class MapToStudentSignUpResponseDto {

    public StudentSignUpResponseDto mapToDto(StudentSignUp signUp) {
        if (signUp == null) return null;
        StudentSignUpResponseDto dto = new StudentSignUpResponseDto();
        dto.setName(signUp.getName());
        dto.setEmail(signUp.getEmail());
        dto.setMessage("Student signup successful");
        return dto;
    }
}