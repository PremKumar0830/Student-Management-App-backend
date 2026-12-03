package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentSignUpResponseDto;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Student;
import org.example.studentmanagementandacademicrecordsystemapi.entity.StudentSignUp;
import org.example.studentmanagementandacademicrecordsystemapi.exception.DuplicateResource;
import org.example.studentmanagementandacademicrecordsystemapi.repository.StudentSignUpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class StudentSignUpService {

    @Autowired
    private StudentSignUpRepository studentSignUpRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public StudentSignUpResponseDto studentSignUp(StudentSignUp studentSignUp) throws DuplicateResource {

        Boolean isPresent = studentSignUpRepository.existsByEmail(studentSignUp.getEmail());

        if(isPresent){
            throw new DuplicateResource("Already registered with the email");
        }

        String encodedPassword = passwordEncoder.encode(studentSignUp.getPassword());

        StudentSignUpResponseDto studentSignUpResponseDto = new StudentSignUpResponseDto();
        studentSignUpResponseDto.setEmail(studentSignUp.getEmail());
        studentSignUpResponseDto.setName(studentSignUp.getName());
        studentSignUpResponseDto.setMessage("Student signup successful");

        StudentSignUp toBeStored = new StudentSignUp();
        toBeStored.setEmail(studentSignUp.getEmail());
        toBeStored.setName(studentSignUp.getName());
        toBeStored.setPhoneNo(studentSignUp.getPhoneNo());
        toBeStored.setPassword(encodedPassword);
        toBeStored.setSignedUpAt(LocalDateTime.now());

        studentSignUpRepository.save(toBeStored);

        return studentSignUpResponseDto;
    }


}
